package com.kittycatcasey.freezeblocker;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.PushReaction;

public class BlockingTorchBlock extends TorchBlock {
    public static final IntegerProperty STRENGTH = IntegerProperty.create( "blocking_torch_strength", 1, 8 );

    public BlockingTorchBlock() {
        super(ParticleTypes.FLAME, BlockBehaviour.Properties.of()
                .noCollission()
                .instabreak()
                .lightLevel( state -> 14 )
                .sound(SoundType.WOOD)
                .pushReaction(PushReaction.DESTROY));

        registerDefaultState( getStateDefinition().any().setValue(STRENGTH, 1 ) );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add( STRENGTH );
    }

    public static int getRadiusForStrength(int strength ) {
        return strength * 8;
    }
}
