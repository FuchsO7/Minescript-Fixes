package de.minescript_fixes;

import net.fabricmc.api.ClientModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MinescriptFixes implements ClientModInitializer {
	public static final String MOD_ID = "minescript-fixes";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static boolean allowSpecialFloatingPointSerialization = false;
	public static boolean triggerChatListenerOnServerSystemMessages = false;

	@Override
	public void onInitializeClient() {
		LOGGER.debug("Initialized Minescript fixes!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
