package com.serilum.stickyenchantinglapis.config;

import com.serilum.collective.config.DuskConfig;
import com.serilum.stickyenchantinglapis.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<>();

	@Entry public static boolean dropLapisWhenBrokenInCreative = true;

	public static void initConfig() {
		configMetaData.put("dropLapisWhenBrokenInCreative", Arrays.asList(
			"Whether the stored lapis drops when the enchanting table is broken in creative mode."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}
