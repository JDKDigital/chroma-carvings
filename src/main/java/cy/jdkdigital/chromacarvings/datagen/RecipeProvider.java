package cy.jdkdigital.chromacarvings.datagen;

import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.registry.ModTags;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class RecipeProvider extends net.minecraft.data.recipes.RecipeProvider implements IConditionBuilder
{
    public RecipeProvider(PackOutput gen, CompletableFuture<HolderLookup.Provider> registries) {
        super(gen, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        // Overwrite vanilla pumpkin recipes
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, Items.PUMPKIN_PIE)
                .requires(Tags.Items.PUMPKINS_NORMAL)
                .requires(Items.SUGAR)
                .requires(Tags.Items.EGGS)
                .unlockedBy("has_carved_pumpkin", has(Tags.Items.PUMPKINS_CARVED))
                .unlockedBy("has_pumpkin", has(Tags.Items.PUMPKINS_NORMAL))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.PUMPKIN_SEEDS, 4)
                .requires(Tags.Items.PUMPKINS_NORMAL)
                .unlockedBy("has_pumpkin", has(Tags.Items.PUMPKINS_NORMAL))
                .save(recipeOutput);

        Registrator.PUMPKINS.forEach((dyeColor, block) -> {
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, block.get().asItem())
                    .unlockedBy("has_pumpkin", has(ModTags.Items.PUMPKINS))
                    .unlockedBy("has_dye", has(dyeColor.getTag()))
                    .requires(ModTags.Items.PUMPKINS)
                    .requires(dyeColor.getTag())
                    .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(ChromaCarvings.MODID, dyeColor.getSerializedName() + "_pumpkin_from_dye"));
        });
        Registrator.CARVED_PUMPKINS.forEach((dyeColor, block) -> {
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, block.get().asItem())
                    .unlockedBy("has_carved_pumpkin", has(ModTags.Items.PUMPKINS_CARVED))
                    .unlockedBy("has_dye", has(dyeColor.getTag()))
                    .requires(ModTags.Items.PUMPKINS_CARVED)
                    .requires(dyeColor.getTag())
                    .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(ChromaCarvings.MODID, dyeColor.getSerializedName() + "_carved_pumpkin_from_dye"));
        });
        Registrator.JACKOS.forEach((dyeColor, block) -> {
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, block.get().asItem())
                    .unlockedBy("has_jack_o_lantern", has(ModTags.Items.JACK_O_LANTERNS))
                    .unlockedBy("has_dye", has(dyeColor.getTag()))
                    .requires(ModTags.Items.JACK_O_LANTERNS)
                    .requires(dyeColor.getTag())
                    .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(ChromaCarvings.MODID, dyeColor.getSerializedName() + "_jack_o_lantern_from_dye"));
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, block.get().asItem())
                    .unlockedBy("has_jack_o_lantern", has(ModTags.Items.JACK_O_LANTERNS))
                    .unlockedBy("has_torch", has(Items.TORCH))
                    .requires(ModTags.Items.JACK_O_LANTERNS)
                    .requires(Items.TORCH)
                    .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(ChromaCarvings.MODID, dyeColor.getSerializedName() + "_jack_o_lantern"));
        });
    }
}
