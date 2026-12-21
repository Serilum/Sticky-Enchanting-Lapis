package com.serilum.stickyenchantinglapis;

import com.serilum.stickyenchantinglapis.config.ConfigHandler;
import com.serilum.stickyenchantinglapis.networking.PacketRegistration;

public class ModCommon {

	public static void init() {
		ConfigHandler.initConfig();
		registerPackets();

		load();
	}

	private static void load() {
		
	}

	public static void registerPackets() {
		new PacketRegistration().init();
	}
}