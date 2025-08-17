package cy.jdkdigital.chromacarvings.registry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags
{
    public static class Blocks {
        public static TagKey<Block> PUMPKINS = BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", "pumpkins"));
        public static TagKey<Block> PUMPKINS_CARVED = BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", "pumpkins/carved"));
        public static TagKey<Block> JACK_O_LANTERNS = BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", "pumpkins/jack_o_lanterns"));
    }

    public static class Items {
        public static TagKey<Item> PUMPKINS = ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "pumpkins"));
        public static TagKey<Item> PUMPKINS_CARVED = ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "pumpkins/carved"));
        public static TagKey<Item> JACK_O_LANTERNS = ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", "pumpkins/jack_o_lanterns"));
    }
}
