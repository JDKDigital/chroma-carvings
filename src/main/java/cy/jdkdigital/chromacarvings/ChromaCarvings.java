package cy.jdkdigital.chromacarvings;

import com.mojang.logging.LogUtils;
import cy.jdkdigital.chromacarvings.common.entity.ColoredSnowGolem;
import cy.jdkdigital.chromacarvings.registry.Registrator;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.SnowGolem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ChromaCarvings.MODID)
public class ChromaCarvings
{
    public static final String MODID = "chromacarvings";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ChromaCarvings(IEventBus modEventBus, ModContainer modContainer) {
        Registrator.register();

        Registrator.ENTITIES.register(modEventBus);
        Registrator.BLOCKS.register(modEventBus);
        Registrator.ITEMS.register(modEventBus);
    }

    public static EntityType<?> getGolemFromPumpkin(BlockState pumpkin) {
        ResourceLocation name = BuiltInRegistries.BLOCK.getKey(pumpkin.getBlock()).withPath(p -> p.replace("_carved_pumpkin", "").replace("_jack_o_lantern", ""));
        return BuiltInRegistries.ENTITY_TYPE.get(name.withPath(p -> p + "_snow_golem"));
    }
}
