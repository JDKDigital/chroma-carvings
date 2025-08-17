package cy.jdkdigital.chromacarvings.event;

import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.minecraft.world.entity.animal.SnowGolem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = ChromaCarvings.MODID)
public class ModEventHandler
{
    @SubscribeEvent
    public static void onEntityAttributeCreate(EntityAttributeCreationEvent event) {
        Registrator.SNOW_GOLEMS.forEach((dyeColor, entity) -> {
            event.put(entity.get(), SnowGolem.createAttributes().build());
        });
    }

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.COLORED_BLOCKS)) {
            for (DeferredHolder<Item, ? extends Item> item : Registrator.ITEMS.getEntries()) {
                event.accept(item.value());
            }
        }
    }
}
