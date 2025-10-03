package com.kittycatcasey.freezeblocker;

import com.google.common.collect.ImmutableSet;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@net.neoforged.fml.common.Mod(Mod.MODID)
public class Mod {
    public static final String MODID = "kittycatcasey_freezeblocker";
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<PoiType> POIS = DeferredRegister.create(Registries.POINT_OF_INTEREST_TYPE, MODID);

    public static final DeferredBlock<Block> TORCH_BLOCK = BLOCKS.register("blocking_torch", () -> new BlockingTorchBlock());
    public static final DeferredItem<BlockItem> TORCH_1_BLOCK_ITEM = ITEMS.registerItem("blocking_torch_1", props -> new BlockingTorchBlockItem(TORCH_BLOCK.get(), 1, props));
    public static final DeferredItem<BlockItem> TORCH_2_BLOCK_ITEM = ITEMS.registerItem("blocking_torch_2", props -> new BlockingTorchBlockItem(TORCH_BLOCK.get(), 2, props));
    public static final DeferredItem<BlockItem> TORCH_3_BLOCK_ITEM = ITEMS.registerItem("blocking_torch_3", props -> new BlockingTorchBlockItem(TORCH_BLOCK.get(), 3, props));
    public static final DeferredItem<BlockItem> TORCH_4_BLOCK_ITEM = ITEMS.registerItem("blocking_torch_4", props -> new BlockingTorchBlockItem(TORCH_BLOCK.get(), 4, props));
    public static final DeferredItem<BlockItem> TORCH_5_BLOCK_ITEM = ITEMS.registerItem("blocking_torch_5", props -> new BlockingTorchBlockItem(TORCH_BLOCK.get(), 5, props));
    public static final DeferredItem<BlockItem> TORCH_6_BLOCK_ITEM = ITEMS.registerItem("blocking_torch_6", props -> new BlockingTorchBlockItem(TORCH_BLOCK.get(), 6, props));
    public static final DeferredItem<BlockItem> TORCH_7_BLOCK_ITEM = ITEMS.registerItem("blocking_torch_7", props -> new BlockingTorchBlockItem(TORCH_BLOCK.get(), 7, props));
    public static final DeferredItem<BlockItem> TORCH_8_BLOCK_ITEM = ITEMS.registerItem("blocking_torch_8", props -> new BlockingTorchBlockItem(TORCH_BLOCK.get(), 8, props));
    public static final DeferredHolder<PoiType, PoiType> TORCH_BLOCK_POI = POIS.register( "blocking_torch", () -> new PoiType(ImmutableSet.copyOf( TORCH_BLOCK.get().getStateDefinition().getPossibleStates() ), 0, 128));

    public Mod(IEventBus modEventBus, ModContainer modContainer) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        POIS.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(TORCH_1_BLOCK_ITEM);
            event.accept(TORCH_2_BLOCK_ITEM);
            event.accept(TORCH_3_BLOCK_ITEM);
            event.accept(TORCH_4_BLOCK_ITEM);
            event.accept(TORCH_5_BLOCK_ITEM);
            event.accept(TORCH_6_BLOCK_ITEM);
            event.accept(TORCH_7_BLOCK_ITEM);
            event.accept(TORCH_8_BLOCK_ITEM);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
