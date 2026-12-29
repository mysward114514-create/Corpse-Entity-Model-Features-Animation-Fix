"""Build against the local NeoForge installation with JDK 25."""
import hashlib
import os
from pathlib import Path
import subprocess
from zipfile import ZipFile, ZIP_DEFLATED

os.chdir(Path(__file__).resolve().parent)
game = Path(os.environ["NEW"])
libs = game.parents[1] / "libraries"
jars = [next((game / "mods").glob(prefix + "*.jar")) for prefix in
        ("corpse-neoforge-", "entity_model_features-", "entity_texture_features-")]
for prefix in ("minecraft-client-patched-26.3.0.119", "neoforge-26.3.0.119-universal",
               "loader-12.0.17", "mergetool-2.0.7-api", "bus-8.0.5", "authlib-10.0.77",
               "datafixerupper-10.0.21", "brigadier-1.3.11", "jspecify-1.0.0", "guava-33.6.0-jre",
               "joml-1.10.9", "fastutil-8.5.18", "sponge-mixin-0.17.5+mixin.0.8.7"):
    jars.append(next(libs.rglob(prefix + ".jar")))
extras = Path("build/mixinextras.jar")
extras.parent.mkdir(exist_ok=True)
with ZipFile(next(j for j in jars if j.name.startswith("neoforge-"))) as neo:
    extras.write_bytes(neo.read("META-INF/jarjar/mixinextras-neoforge-0.5.5.jar"))
jars.append(extras)
subprocess.run(["javac", "-encoding", "UTF-8", "-proc:none", "-cp",
                os.pathsep.join(map(str, jars)), "-d", "build", *Path("src").glob("*.java")], check=True)
output = Path("dist/journey-corpse-pose-26.3-1.0.0.jar")
output.parent.mkdir(exist_ok=True)
with ZipFile(output, "w", ZIP_DEFLATED) as z:
    z.write("src/neoforge.mods.toml", "META-INF/neoforge.mods.toml")
    z.write("src/journey_corpse_pose.mixins.json", "journey_corpse_pose.mixins.json")
    for f in Path("build").rglob("*.class"):
        z.write(f, f.relative_to("build"))
with ZipFile(output) as z:
    assert z.testzip() is None
print(output, hashlib.sha256(output.read_bytes()).hexdigest())
