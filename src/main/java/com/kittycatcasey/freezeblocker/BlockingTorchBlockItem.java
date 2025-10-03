package com.kittycatcasey.freezeblocker;

import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class BlockingTorchBlockItem extends BlockItem {
    public final int strength;

    public BlockingTorchBlockItem(Block block, int strength, Properties properties) {
        super(block, properties);
        this.strength = strength;
    }

    @Override
    protected @Nullable BlockState getPlacementState(@NotNull BlockPlaceContext context) {
        return getBlock().defaultBlockState().setValue( BlockingTorchBlock.STRENGTH, strength );
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        tooltipComponents.add( Component.translatable( "item." + Mod.MODID + ".blocking_torch.tooltip.range", BlockingTorchBlock.getRadiusForStrength( strength ) ) );
    }
}
