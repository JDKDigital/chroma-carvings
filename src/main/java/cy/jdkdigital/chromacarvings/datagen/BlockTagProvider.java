package cy.jdkdigital.chromacarvings.datagen;

import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.registry.ModTags;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class BlockTagProvider extends BlockTagsProvider
{
    public BlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, ExistingFileHelper helper) {
        super(output, provider, ChromaCarvings.MODID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        var PUMPKINS = tag(ModTags.Blocks.PUMPKINS);
        var PUMPKINS_CARVED = tag(ModTags.Blocks.PUMPKINS_CARVED);
        var JACKOS = tag(ModTags.Blocks.JACK_O_LANTERNS);
        var ENDERMAN_HOLDABLE = tag(BlockTags.ENDERMAN_HOLDABLE);
        var MINEABLE_AXE = tag(BlockTags.MINEABLE_WITH_AXE);
        var SWORD_EFFICIENT = tag(BlockTags.SWORD_EFFICIENT);

        Registrator.PUMPKINS.forEach((dyeColor, block) -> PUMPKINS.add(block.get()));
        Registrator.CARVED_PUMPKINS.forEach((dyeColor, block) -> PUMPKINS_CARVED.add(block.get()));
        Registrator.JACKOS.forEach((dyeColor, block) -> JACKOS.add(block.get()));

        Registrator.PUMPKINS.forEach((dyeColor, block) -> MINEABLE_AXE.add(block.get()));
        Registrator.CARVED_PUMPKINS.forEach((dyeColor, block) -> MINEABLE_AXE.add(block.get()));
        Registrator.JACKOS.forEach((dyeColor, block) -> MINEABLE_AXE.add(block.get()));

        Registrator.PUMPKINS.forEach((dyeColor, block) -> SWORD_EFFICIENT.add(block.get()));
        Registrator.CARVED_PUMPKINS.forEach((dyeColor, block) -> SWORD_EFFICIENT.add(block.get()));
        Registrator.JACKOS.forEach((dyeColor, block) -> SWORD_EFFICIENT.add(block.get()));

        Registrator.PUMPKINS.forEach((dyeColor, block) -> ENDERMAN_HOLDABLE.add(block.get()));
        Registrator.CARVED_PUMPKINS.forEach((dyeColor, block) -> ENDERMAN_HOLDABLE.add(block.get()));
    }

    @Override
    public String getName() {
        return "Chroma Carvings Block Tags Provider";
    }
}
