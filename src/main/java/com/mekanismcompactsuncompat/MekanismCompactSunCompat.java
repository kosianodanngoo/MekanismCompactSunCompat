package com.mekanismcompactsuncompat;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(MekanismCompactSunCompat.MODID)
public class MekanismCompactSunCompat {

    // Define mod id in a common place for everything to reference
    public static final String MODID = "mekanism_compact_sun_compat";

    public static final TagKey<Block> SunTag = BlockTags.create(new ResourceLocation(MekanismCompactSunCompat.MODID, "sun"));

    public MekanismCompactSunCompat() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        MinecraftForge.EVENT_BUS.register(this);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    public static boolean checkSun(Level level, BlockPos blockPos) {
        int minY = Math.max(blockPos.getY(), level.getMinBuildHeight());
        int maxY = Math.min(blockPos.getY() + Config.SUN_SEARCH_RANGE.get(), level.getMaxBuildHeight() - 1);
        if (minY > maxY) return false;

        BlockPos.MutableBlockPos pos = blockPos.mutable().setY(minY);
        for (int cy = minY; cy <= maxY; cy++) {
            pos.setY(cy);
            BlockState state = level.getBlockState(pos);
            if (state.is(SunTag)) {
                return true;
            }
            if (!state.propagatesSkylightDown(level, pos)) {
                return false;
            }
        }
        return false;
    }
}
