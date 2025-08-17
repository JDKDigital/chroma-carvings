package cy.jdkdigital.chromacarvings.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Equipable;

public class ColoredEquipableCarvedPumpkinBlock extends ColoredCarvedPumpkinBlock implements Equipable
{
    public static final MapCodec<ColoredEquipableCarvedPumpkinBlock> CODEC = simpleCodec(ColoredEquipableCarvedPumpkinBlock::new);

    @Override
    public MapCodec<ColoredEquipableCarvedPumpkinBlock> codec() {
        return CODEC;
    }

    public ColoredEquipableCarvedPumpkinBlock(Properties properties) {
        super(properties);
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.HEAD;
    }
}
