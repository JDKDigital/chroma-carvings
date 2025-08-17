package cy.jdkdigital.chromacarvings.datagen;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.models.blockstates.*;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class BlockModelProvider implements DataProvider
{
    protected final PackOutput packOutput;

    protected final Map<ResourceLocation, Supplier<JsonElement>> models = new HashMap<>();

    public BlockModelProvider(PackOutput packOutput) {
        this.packOutput = packOutput;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        Map<Block, BlockStateGenerator> blockModels = Maps.newHashMap();
        Consumer<BlockStateGenerator> blockStateOutput = (blockStateGenerator) -> {
            Block block = blockStateGenerator.getBlock();
            BlockStateGenerator blockstategenerator = blockModels.put(block, blockStateGenerator);
            if (blockstategenerator != null) {
                throw new IllegalStateException("Duplicate blockstate definition for " + block);
            }
        };
        Map<ResourceLocation, Supplier<JsonElement>> itemModels = Maps.newHashMap();
        BiConsumer<ResourceLocation, Supplier<JsonElement>> modelOutput = (resourceLocation, elementSupplier) -> {
            Supplier<JsonElement> supplier = itemModels.put(resourceLocation, elementSupplier);
            if (supplier != null) {
                throw new IllegalStateException("Duplicate model definition for " + resourceLocation);
            }
        };

        ModelGenerator generator = new ModelGenerator();
        try {
            generator.registerStatesAndModels(blockStateOutput, modelOutput);
        } catch (Exception e) {
            ChromaCarvings.LOGGER.error("Error registering states and models", e);
        }

        Registrator.PUMPKINS.forEach((dyeColor, holder) -> {
            addBlockItemParentModel(holder.get(), "", "", itemModels);
        });
        Registrator.CARVED_PUMPKINS.forEach((dyeColor, holder) -> {
            addBlockItemParentModel(holder.get(), "", "", itemModels);
        });
        Registrator.JACKOS.forEach((dyeColor, holder) -> {
            addBlockItemParentModel(holder.get(), "", "", itemModels);
        });

        PackOutput.PathProvider blockstatePathProvider = packOutput.createPathProvider(PackOutput.Target.RESOURCE_PACK, "blockstates");
        PackOutput.PathProvider modelPathProvider = packOutput.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models");

        List<CompletableFuture<?>> output = new ArrayList<>();
        blockModels.forEach((block, supplier) -> {
            output.add(DataProvider.saveStable(cache, supplier.get(), blockstatePathProvider.json(BuiltInRegistries.BLOCK.getKey(block))));
        });
        itemModels.forEach((rLoc, supplier) -> {
            output.add(DataProvider.saveStable(cache, supplier.get(), modelPathProvider.json(rLoc)));
        });

        return CompletableFuture.allOf(output.toArray(CompletableFuture[]::new));
    }

    private void addItemModel(Item item, Supplier<JsonElement> supplier, Map<ResourceLocation, Supplier<JsonElement>> itemModels) {
        if (item != null) {
            ResourceLocation resourcelocation = ModelLocationUtils.getModelLocation(item);
            if (!itemModels.containsKey(resourcelocation)) {
                itemModels.put(resourcelocation, supplier);
            }
        }
    }

    private void addBlockItemParentModel(Block block, String prefix, String suffix, Map<ResourceLocation, Supplier<JsonElement>> itemModels) {
        Item item = Item.BY_BLOCK.get(block);
        if (item != null) {
            var rl = BuiltInRegistries.BLOCK.getKey(block);
            addItemParentModel(item, rl, "block/" + prefix, suffix, itemModels);
        }
    }

    private void addItemParentModel(Item item, ResourceLocation rl, String prefix, String suffix, Map<ResourceLocation, Supplier<JsonElement>> itemModels) {
        addItemModel(item, new DelegatedModel(ResourceLocation.fromNamespaceAndPath(rl.getNamespace(), prefix + rl.getPath() + suffix)), itemModels);
    }

    @Override
    public String getName() {
        return "Chroma Carvings Blockstate and Model generator";
    }

    static class ModelGenerator
    {
        Consumer<BlockStateGenerator> blockStateOutput;
        BiConsumer<ResourceLocation, Supplier<JsonElement>> modelOutput;

        protected void registerStatesAndModels(Consumer<BlockStateGenerator> blockStateOutput, BiConsumer<ResourceLocation, Supplier<JsonElement>> modelOutput) {
            this.blockStateOutput = blockStateOutput;
            this.modelOutput = modelOutput;

            Registrator.PUMPKINS.forEach((dyeColor, block) -> {
                this.createPumpkin(block.get());
            });
            Registrator.CARVED_PUMPKINS.forEach((dyeColor, block) -> {
                this.createPumpkinVariant(block.get(), dyeColor);
            });
            Registrator.JACKOS.forEach((dyeColor, block) -> {
                this.createPumpkinVariant(block.get(), dyeColor);
            });
        }

        private void createPumpkin(Block block) {
            ModelTemplate pumpkinBaseModel = new ModelTemplate(Optional.of( ModelLocationUtils.getModelLocation(Blocks.PUMPKIN)), Optional.empty(), TextureSlot.END, TextureSlot.SIDE);
            TextureMapping mapping = new TextureMapping()
                    .put(TextureSlot.END, TextureMapping.getBlockTexture(block, "_top"))
                    .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side"));
            ResourceLocation model = pumpkinBaseModel.create(block, mapping, this.modelOutput);
            this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block, Variant.variant().with(VariantProperties.MODEL, model)));
        }

        private void createPumpkinVariant(Block pumpkinBlock, DyeColor color) {
            TextureMapping textureMapping = new TextureMapping().put(TextureSlot.SIDE, ResourceLocation.fromNamespaceAndPath(ChromaCarvings.MODID, "block/" + color.getSerializedName() + "_pumpkin_side")).put(TextureSlot.END, ResourceLocation.fromNamespaceAndPath(ChromaCarvings.MODID, "block/" + color.getSerializedName() + "_pumpkin_top"));

            ResourceLocation resourcelocation = ModelTemplates.CUBE_ORIENTABLE.create(pumpkinBlock, textureMapping.copyAndUpdate(TextureSlot.FRONT, TextureMapping.getBlockTexture(pumpkinBlock)), this.modelOutput);
            this.blockStateOutput.accept(MultiVariantGenerator.multiVariant(pumpkinBlock, Variant.variant().with(VariantProperties.MODEL, resourcelocation)).with(createHorizontalFacingDispatch()));
        }

        private static PropertyDispatch createHorizontalFacingDispatch() {
            return PropertyDispatch.property(BlockStateProperties.HORIZONTAL_FACING)
                    .select(Direction.EAST, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                    .select(Direction.SOUTH, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                    .select(Direction.WEST, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                    .select(Direction.NORTH, Variant.variant());
        }
    }
}
