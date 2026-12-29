package journey.corpsepose.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import de.maxhenkel.corpse.entities.CorpseRenderer;
import de.maxhenkel.corpse.entities.CorpseRenderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import traben.entity_model_features.models.animation.state.EMFEntityRenderState;
import traben.entity_model_features.models.parts.EMFModelPartRoot;
import traben.entity_texture_features.features.state.ETFState;

@Mixin(CorpseRenderer.class)
abstract class CorpseRendererMixin {
    // Corpse calls the nested renderer directly, bypassing the dispatcher's ETF context.
    // Activate the dummy before EMF captures the model variant and pose for deferred drawing.
    @WrapMethod(method = "submit(Lde/maxhenkel/corpse/entities/CorpseRenderState;" +
            "Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;" +
            "Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V")
    private void journey$submitCorpse(CorpseRenderState state, PoseStack pose, SubmitNodeCollector collector,
                                      CameraRenderState camera, Operation<Void> original) {
        var dummy = EMFEntityRenderState.from(state.skeleton ? state.skeletonRenderState : state.playerRenderState);
        var dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        var renderer = state.skeleton ? dispatcher.getRenderer(state.skeletonRenderState)
                                      : dispatcher.getRenderer(state.playerRenderState);
        var root = renderer instanceof LivingEntityRenderer<?, ?, ?> living &&
                   living.getModel().root() instanceof EMFModelPartRoot emf ? emf : null;
        int previous = root == null ? 0 : root.currentModelVariant;
        boolean push = dummy != null && ETFState.state() != dummy;
        if (push) ETFState.mount(dummy);
        try {
            // On the first draw EMF hasn't indexed this model under its entity type yet.
            if (root != null && root.currentModelVariant != 0) root.setVariantStateTo(0);
            original.call(state, pose, collector, camera);
        } finally {
            if (push) ETFState.unMount();
            if (root != null && root.currentModelVariant != previous) root.setVariantStateTo(previous);
        }
    }
}
