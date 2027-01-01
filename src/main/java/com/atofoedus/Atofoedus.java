package com.atofoedus;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Atofoedus implements ModInitializer {
	public static final String MOD_ID = "atofoedus";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final Item FOEDITE = Registry.register(
			BuiltInRegistries.ITEM, id("foedite"),
			new Item(new Item.Properties()));

	public static final Block FOEDITE_ORE = Registry.register(
			BuiltInRegistries.BLOCK, id("foedite_ore"),
			new DropExperienceBlock(UniformInt.of(3, 7),
					BlockBehaviour.Properties.of()
							.strength(10.0f, 1200.0f)
							.sound(SoundType.DEEPSLATE)));

	public static final Item FOEDITE_ORE_ITEM = Registry.register(
			BuiltInRegistries.ITEM, id("foedite_ore"),
			new BlockItem(FOEDITE_ORE, new Item.Properties()));

	@Override
	public void onInitialize() {
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
				.register(entries -> {
					entries.accept(FOEDITE);
					entries.accept(FOEDITE_ORE_ITEM);
				});
		LOGGER.info("Atofoedus loaded");
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}