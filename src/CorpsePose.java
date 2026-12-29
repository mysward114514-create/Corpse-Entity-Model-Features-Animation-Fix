package journey.corpsepose;

import de.maxhenkel.corpse.entities.DummyPlayer;
import de.maxhenkel.corpse.entities.DummySkeleton;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import traben.entity_model_features.EMFAnimationApi;

@Mod(value = "journey_corpse_pose", dist = Dist.CLIENT)
public final class CorpsePose {
    public CorpsePose(IEventBus bus) {
        bus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(CorpsePose::register));
    }

    private static void register() {
        try {
            // A dummy can share its owner's UUID. Match the rendering object itself.
            EMFAnimationApi.registerVanillaModelCondition(entity ->
                entity instanceof DummyPlayer || entity instanceof DummySkeleton);
        } catch (Exception e) {
            throw new IllegalStateException("Could not register the Corpse model condition with EMF", e);
        }
    }
}
