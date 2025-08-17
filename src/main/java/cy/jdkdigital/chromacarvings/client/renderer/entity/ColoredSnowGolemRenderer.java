package cy.jdkdigital.chromacarvings.client.renderer.entity;

import cy.jdkdigital.chromacarvings.client.renderer.entity.layer.ColoredSnowGolemHeadLayer;
import cy.jdkdigital.chromacarvings.common.entity.ColoredSnowGolem;
import net.minecraft.client.model.SnowGolemModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ColoredSnowGolemRenderer extends MobRenderer<ColoredSnowGolem, SnowGolemModel<ColoredSnowGolem>>
{
    private static final ResourceLocation SNOW_GOLEM_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/snow_golem.png");

    public ColoredSnowGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new SnowGolemModel<>(context.bakeLayer(ModelLayers.SNOW_GOLEM)), 0.5F);
        this.addLayer(new ColoredSnowGolemHeadLayer(this, context.getBlockRenderDispatcher(), context.getItemRenderer()));
    }

    public ResourceLocation getTextureLocation(ColoredSnowGolem entity) {
        return SNOW_GOLEM_LOCATION;
    }
}

