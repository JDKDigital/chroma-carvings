package cy.jdkdigital.chromacarvings.event;

import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.client.renderer.entity.ColoredSnowGolemRenderer;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = ChromaCarvings.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class ClientEvent
{
    @SubscribeEvent
    public static void registerEntityRendering(EntityRenderersEvent.RegisterRenderers event) {
        Registrator.SNOW_GOLEMS.forEach((dyeColor, entity) -> {
            event.registerEntityRenderer(entity.get(), ColoredSnowGolemRenderer::new);
        });
    }
}
