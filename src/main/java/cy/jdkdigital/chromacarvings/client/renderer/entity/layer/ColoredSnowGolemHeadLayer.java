package cy.jdkdigital.chromacarvings.client.renderer.entity.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.common.entity.ColoredSnowGolem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.SnowGolemModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class ColoredSnowGolemHeadLayer extends RenderLayer<ColoredSnowGolem, SnowGolemModel<ColoredSnowGolem>>
{
    private final BlockRenderDispatcher blockRenderer;
    private final ItemRenderer itemRenderer;

    public ColoredSnowGolemHeadLayer(RenderLayerParent<ColoredSnowGolem, SnowGolemModel<ColoredSnowGolem>> renderer, BlockRenderDispatcher blockRenderer, ItemRenderer itemRenderer) {
        super(renderer);
        this.blockRenderer = blockRenderer;
        this.itemRenderer = itemRenderer;
    }

    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, ColoredSnowGolem golem, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (golem.hasPumpkin()) {
            boolean flag = Minecraft.getInstance().shouldEntityAppearGlowing(golem) && golem.isInvisible();
            if (!golem.isInvisible() || flag) {
                poseStack.pushPose();
                this.getParentModel().getHead().translateAndRotate(poseStack);
                poseStack.translate(0.0F, -0.34375F, 0.0F);
                poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
                poseStack.scale(0.625F, -0.625F, -0.625F);
                ItemStack itemstack = new ItemStack(BuiltInRegistries.ITEM.get(BuiltInRegistries.ENTITY_TYPE.getKey(golem.getType()).withPath(p -> p.replace("snow_golem", "carved_pumpkin"))));
                if (flag) {
                    BlockState blockstate = Blocks.CARVED_PUMPKIN.defaultBlockState();
                    BakedModel bakedmodel = this.blockRenderer.getBlockModel(blockstate);
                    int i = LivingEntityRenderer.getOverlayCoords(golem, 0.0F);
                    poseStack.translate(-0.5F, -0.5F, -0.5F);
                    this.blockRenderer.getModelRenderer().renderModel(poseStack.last(), buffer.getBuffer(RenderType.outline(TextureAtlas.LOCATION_BLOCKS)), blockstate, bakedmodel, 0.0F, 0.0F, 0.0F, packedLight, i);
                } else {
                    this.itemRenderer.renderStatic(golem, itemstack, ItemDisplayContext.HEAD, false, poseStack, buffer, golem.level(), packedLight, LivingEntityRenderer.getOverlayCoords(golem, 0.0F), golem.getId());
                }

                poseStack.popPose();
            }
        }
    }
}
