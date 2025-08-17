package cy.jdkdigital.chromacarvings.datagen;

import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.registry.ModTags;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class ItemTagProvider extends ItemTagsProvider
{
    public ItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> future, CompletableFuture<TagLookup<Block>> provider, ExistingFileHelper helper) {
        super(output, future, provider, ChromaCarvings.MODID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copy(ModTags.Blocks.PUMPKINS, ModTags.Items.PUMPKINS);
        copy(ModTags.Blocks.PUMPKINS_CARVED, ModTags.Items.PUMPKINS_CARVED);
        copy(ModTags.Blocks.JACK_O_LANTERNS, ModTags.Items.JACK_O_LANTERNS);

        var PUMPKIN_CROPS = tag(Tags.Items.CROPS_PUMPKIN);
        var PUMPKINS_NORMAL = tag(Tags.Items.PUMPKINS_NORMAL);
        var EQUIPPABLE = tag(ItemTags.EQUIPPABLE_ENCHANTABLE);
        var VANISHING = tag(ItemTags.VANISHING_ENCHANTABLE);

        Registrator.PUMPKINS.forEach((color, holder) -> PUMPKIN_CROPS.add(holder.get().asItem()));
        Registrator.PUMPKINS.forEach((color, holder) -> PUMPKINS_NORMAL.add(holder.get().asItem()));
        Registrator.CARVED_PUMPKINS.forEach((color, holder) -> EQUIPPABLE.add(holder.get().asItem()));
        Registrator.CARVED_PUMPKINS.forEach((color, holder) -> VANISHING.add(holder.get().asItem()));
    }

    @Override
    public String getName() {
        return "Chroma Carvings Item Tags Provider";
    }
}
