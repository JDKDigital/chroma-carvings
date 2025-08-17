package cy.jdkdigital.chromacarvings.common.block;

import cy.jdkdigital.chromacarvings.ChromaCarvings;
import cy.jdkdigital.chromacarvings.registry.ModTags;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.SnowGolem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarvedPumpkinBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.block.state.pattern.BlockPattern;
import net.minecraft.world.level.block.state.pattern.BlockPatternBuilder;
import net.minecraft.world.level.block.state.predicate.BlockStatePredicate;
import net.neoforged.neoforge.registries.DeferredHolder;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ColoredCarvedPumpkinBlock extends CarvedPumpkinBlock
{
    @Nullable
    private BlockPattern snowGolemFull;
    @Nullable
    private BlockPattern ironGolemFull;

    private static final Predicate<BlockState> PUMPKINS_PREDICATE = state -> state != null && (state.is(ModTags.Blocks.PUMPKINS_CARVED) || state.is(ModTags.Blocks.JACK_O_LANTERNS));

    public ColoredCarvedPumpkinBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        if (!oldState.is(state.getBlock())) {
            this.trySpawnGolem(level, pos);
        }
    }

    private void trySpawnGolem(Level level, BlockPos pos) {
        BlockPattern.BlockPatternMatch snowGolemBlockPattern = this.getOrCreateSnowGolemFull().find(level, pos);
        if (snowGolemBlockPattern != null) {
            var blockAt = snowGolemBlockPattern.getBlock(0, 0, 0).getState();
            var golemType = ChromaCarvings.getGolemFromPumpkin(blockAt);
            Entity snowgolem = golemType.create(level);
            if (snowgolem != null) {
                spawnGolemInWorld(level, snowGolemBlockPattern, snowgolem, snowGolemBlockPattern.getBlock(0, 2, 0).getPos());
            }
        } else {
            BlockPattern.BlockPatternMatch ironGolemBlockPattern = this.getOrCreateIronGolemFull().find(level, pos);
            if (ironGolemBlockPattern != null) {
                IronGolem irongolem = EntityType.IRON_GOLEM.create(level);
                if (irongolem != null) {
                    irongolem.setPlayerCreated(true);
                    spawnGolemInWorld(level, ironGolemBlockPattern, irongolem, ironGolemBlockPattern.getBlock(1, 2, 0).getPos());
                }
            }
        }
    }

    private BlockPattern getOrCreateSnowGolemFull() {
        if (this.snowGolemFull == null) {
            this.snowGolemFull = BlockPatternBuilder.start()
                    .aisle("^", "#", "#")
                    .where('^', BlockInWorld.hasState(PUMPKINS_PREDICATE))
                    .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.SNOW_BLOCK)))
                    .build();
        }

        return this.snowGolemFull;
    }

    private BlockPattern getOrCreateIronGolemFull() {
        if (this.ironGolemFull == null) {
            this.ironGolemFull = BlockPatternBuilder.start()
                    .aisle("~^~", "###", "~#~")
                    .where('^', BlockInWorld.hasState(PUMPKINS_PREDICATE))
                    .where('#', BlockInWorld.hasState(BlockStatePredicate.forBlock(Blocks.IRON_BLOCK)))
                    .where('~', p_284868_ -> p_284868_.getState().isAir())
                    .build();
        }

        return this.ironGolemFull;
    }
}
