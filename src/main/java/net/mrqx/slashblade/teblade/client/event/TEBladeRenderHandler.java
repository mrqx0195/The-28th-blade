package net.mrqx.slashblade.teblade.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mods.flammpfeil.slashblade.event.client.RenderOverrideEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.mrqx.slashblade.teblade.TEBlade;
import net.mrqx.slashblade.teblade.registry.TEBladeDataComponentTypesRegister;
import net.mrqx.slashblade.teblade.utils.ItemStackRecorder;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

/**
 * This class is based on the original work from anythingslashblade by Arcomit.
 * <p>
 * Original source: <a href="https://github.com/Arcomit/anythingslashblade/blob/master/src/main/java/mod/arcomit/anythingslashblade/client/event/BladeRenderHandler.java">Arcomit/anythingslashblade/.../BladeRenderHandler.java</a>
 * <p>
 * License: <a href="https://github.com/Arcomit/anythingslashblade/blob/master/LICENSE">LGPL v2.1</a>
 *
 * @author Arcomit
 */
@EventBusSubscriber(Dist.CLIENT)
public class TEBladeRenderHandler {
    public static final int ITEM_SCALE = 128;
    
    @SubscribeEvent
    public static void onRenderOverrideEvent(RenderOverrideEvent event) {
        ItemStack blade = event.getStack();
        ItemStackRecorder recorder = blade.get(TEBladeDataComponentTypesRegister.BOUND_ITEM_STACK.get());
        if (recorder != null) {
            ItemStack boundItem = recorder.itemStack();
            if (!boundItem.isEmpty()) {
                Minecraft mc = Minecraft.getInstance();
                PoseStack poseStack = event.getPoseStack();
                MultiBufferSource bufferSource = event.getBuffer();
                int packedLight = event.getPackedLightIn();
                ItemRenderer itemRenderer = mc.getItemRenderer();
                String target = event.getTarget();
                
                switch (target) {
                    case "blade", "blade_damaged" -> {
                        event.setCanceled(true);
                        
                        poseStack.pushPose();
                        poseStack.translate(-78, 0, 0);
                        poseStack.scale(ITEM_SCALE, ITEM_SCALE, ITEM_SCALE);
                        poseStack.mulPose(Axis.ZP.rotationDegrees(45));
                        
                        itemRenderer.render(
                            boundItem,
                            ItemDisplayContext.FIXED,
                            false,
                            poseStack,
                            bufferSource,
                            packedLight,
                            OverlayTexture.NO_OVERLAY,
                            itemRenderer.getModel(boundItem, mc.level, null, 0)
                        );
                        
                        poseStack.popPose();
                    }
                    case "item_blade", "item_damaged" -> {
                        event.setTexture(TEBlade.prefix("model/named/dmc3/rebellion_background.png"));
                        
                        poseStack.pushPose();
                        poseStack.translate(0, 0, 16);
                        poseStack.scale(ITEM_SCALE, ITEM_SCALE, ITEM_SCALE);
                        poseStack.mulPose(Axis.ZP.rotationDegrees(165));
                        
                        itemRenderer.render(
                            boundItem,
                            ItemDisplayContext.GUI,
                            false,
                            poseStack,
                            bufferSource,
                            packedLight,
                            OverlayTexture.NO_OVERLAY,
                            itemRenderer.getModel(boundItem, mc.level, null, 0)
                        );
                        poseStack.popPose();
                    }
                    case "effect", "sheath" -> event.setCanceled(true);
                }
            }
        }
    }
}
