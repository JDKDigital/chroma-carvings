package cy.jdkdigital.chromacarvings.registry;

import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.common.block.ColoredCarvedPumpkinBlock;
import cy.jdkdigital.chromacarvings.common.block.ColoredEquipableCarvedPumpkinBlock;
import cy.jdkdigital.chromacarvings.common.block.ColoredPumpkinBlock;
import cy.jdkdigital.chromacarvings.common.entity.ColoredSnowGolem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class Registrator
{
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, ChromaCarvings.MODID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(BuiltInRegistries.BLOCK, ChromaCarvings.MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, ChromaCarvings.MODID);

    public static void register() {}

    public static final Map<DyeColor, DeferredHolder<EntityType<?>, EntityType<ColoredSnowGolem>>> SNOW_GOLEMS = createDyedEntities("snow_golem", EntityType.Builder.of(ColoredSnowGolem::new, MobCategory.MISC).immuneTo(Blocks.POWDER_SNOW).sized(0.7F, 1.9F).eyeHeight(1.7F).clientTrackingRange(8));

    public static final Map<DyeColor, DeferredHolder<Block, Block>> PUMPKINS = createDyedBlocks("pumpkin", () -> new ColoredPumpkinBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PUMPKIN)));
    public static final Map<DyeColor, DeferredHolder<Block, Block>> CARVED_PUMPKINS = createDyedBlocks("carved_pumpkin", () -> new ColoredEquipableCarvedPumpkinBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CARVED_PUMPKIN)));
    public static final Map<DyeColor, DeferredHolder<Block, Block>> JACKOS = createDyedBlocks("jack_o_lantern", () -> new ColoredCarvedPumpkinBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.JACK_O_LANTERN)));

    public static <E extends Entity> Map<DyeColor, DeferredHolder<EntityType<?>, EntityType<E>>> createDyedEntities(String name, EntityType.Builder<E> builder) {
        Map<DyeColor, DeferredHolder<EntityType<?>, EntityType<E>>> entities = new HashMap<>();
        for (DyeColor color : DyeColor.values()) {
            entities.put(color, createEntity(color.getSerializedName() + "_" + name, builder));
        }
        return entities;
    }

    public static <E extends Entity> DeferredHolder<EntityType<?>, EntityType<E>> createEntity(String name, EntityType.Builder<E> builder) {
        DeferredHolder<EntityType<?>, EntityType<E>> entity = ENTITIES.register(name, () -> builder.build(ChromaCarvings.MODID + ":" + name));

        return entity;
    }

    public static Map<DyeColor, DeferredHolder<Block, Block>> createDyedBlocks(String name, Supplier<Block> supplier) {
        Map<DyeColor, DeferredHolder<Block, Block>> blocks = new HashMap<>();
        for (DyeColor color : DyeColor.values()) {
            var block = BLOCKS.register(color.getSerializedName() + "_" + name, supplier);
            createItem(color.getSerializedName() + "_" + name, () -> new BlockItem(block.get(), new Item.Properties()));
            blocks.put(color, block);
        }
        return blocks;
    }

    public static DeferredHolder<Item, Item> createItem(String name, Supplier<Item> supplier) {
        return ITEMS.register(name, supplier);
    }
}
