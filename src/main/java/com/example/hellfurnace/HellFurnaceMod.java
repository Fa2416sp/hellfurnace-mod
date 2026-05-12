package com.example.hellfurnace;

import com.example.hellfurnace.block.HellFurnaceBlock;
import com.example.hellfurnace.block.entity.HellFurnaceBlockEntity;
import com.example.hellfurnace.screen.HellFurnaceScreenHandler;
import net.fabricmc.api.ModInitializer;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class HellFurnaceMod implements ModInitializer {
    public static final String MOD_ID = "hellfurnace";

    public static final Block HELL_FURNACE = new HellFurnaceBlock(AbstractBlock.Settings.copy(Blocks.STONE));
    public static final BlockEntityType<HellFurnaceBlockEntity> HELL_FURNACE_BLOCK_ENTITY = Registry.register(
            Registries.BLOCK_ENTITY_TYPE,
            Identifier.of(MOD_ID, "hell_furnace"),
            BlockEntityType.Builder.create(HellFurnaceBlockEntity::new, HELL_FURNACE).build(null)
    );

    public static final ScreenHandlerType<HellFurnaceScreenHandler> HELL_FURNACE_SCREEN_HANDLER = Registry.register(
            Registries.SCREEN_HANDLER,
            Identifier.of(MOD_ID, "hell_furnace"),
            new ScreenHandlerType<>(HellFurnaceScreenHandler::new, FeatureSet.empty())
    );

    @Override
    public void onInitialize() {
        Registry.register(Registries.BLOCK, Identifier.of(MOD_ID, "hell_furnace"), HELL_FURNACE);
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "hell_furnace"), new BlockItem(HELL_FURNACE, new Item.Settings()));
    }
}
