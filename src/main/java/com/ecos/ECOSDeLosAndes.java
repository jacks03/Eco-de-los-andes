package com.ecos;

import com.ecos.block.ModBlocks;
import com.ecos.equipment.ModSilverArmor;
import com.ecos.equipment.ModSilverTools;
import com.ecos.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ecos.entity.ModEntities;
import com.geckolib.GeckoLib;

import com.ecos.equipment.ModSilverShield;

public class ECOSDeLosAndes implements ModInitializer {

	public static final String MOD_ID = "ecos";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.initialize();
		ModBlocks.initialize();
		ModSilverTools.initialize();
		ModSilverArmor.initialize();
		ModSilverShield.initialize();
		ModEntities.initialize();


		LOGGER.info("ECOS de los Andes se ha iniciado correctamente.");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}