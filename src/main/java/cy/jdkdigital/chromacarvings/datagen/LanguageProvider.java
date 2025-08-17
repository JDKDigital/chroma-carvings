package cy.jdkdigital.chromacarvings.datagen;

import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;

public class LanguageProvider extends net.neoforged.neoforge.common.data.LanguageProvider
{
    public LanguageProvider(PackOutput output, String locale) {
        super(output, ChromaCarvings.MODID, locale);
    }

    @Override
    protected void addTranslations() {
        add("itemGroup." + ChromaCarvings.MODID, "Chroma Carvings");

        Registrator.ITEMS.getEntries().forEach(registryObject -> {
            if (!(registryObject.get() instanceof BlockItem)) {
                add(registryObject.get(), capName(BuiltInRegistries.ITEM.getKey(registryObject.get()).getPath()));
            }
        });
        Registrator.BLOCKS.getEntries().forEach(registryObject -> {
            add(registryObject.get(), capName(BuiltInRegistries.BLOCK.getKey(registryObject.get()).getPath()));
        });
        Registrator.ENTITIES.getEntries().forEach(registryObject -> {
            add(registryObject.get().getDescriptionId(), capName(BuiltInRegistries.ENTITY_TYPE.getKey(registryObject.get()).getPath()));
        });
    }

    @Override
    public String getName() {
        return "Chroma Carvings translation provider";
    }

    private String capName(String name) {
        String[] nameParts = name.split("_");

        for (int i = 0; i < nameParts.length; i++) {
            nameParts[i] = nameParts[i].substring(0, 1).toUpperCase() + nameParts[i].substring(1);
        }

        return String.join(" ", nameParts).replace("Jack O Lantern", "Jack o'Lantern");
    }
}
