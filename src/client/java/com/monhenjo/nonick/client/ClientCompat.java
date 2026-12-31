package com.monhenjo.nonick.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Version-specific client glue. On 1.21.11 the runtime is intermediary-mapped,
 * so reflective lookups by Mojang field or method names fail in production;
 * this branch calls the mapped 1.21.11 API directly instead.
 */
public final class ClientCompat {
	private static final InputConstants.Type KEYBOARD = InputConstants.Type.KEYSYM;

	private ClientCompat() {
	}

	public static InputConstants.Type keyboardType() {
		return KEYBOARD;
	}

	public static Screen currentScreen(Minecraft minecraft) {
		return minecraft.screen;
	}

	public static void setOverlayMessage(Minecraft minecraft, Component message) {
		if (minecraft.gui != null) {
			minecraft.gui.setOverlayMessage(message, false);
		}
	}

	public static void addClientChatMessage(Minecraft minecraft, Component message) {
		if (minecraft.gui != null && minecraft.gui.getChat() != null) {
			minecraft.gui.getChat().addMessage(message);
		}
	}

	public static Object tabList(Minecraft minecraft) {
		return minecraft.gui == null ? null : minecraft.gui.getTabList();
	}

	public static Object hud(Minecraft minecraft) {
		return minecraft.gui;
	}

	public static Object chat(Minecraft minecraft) {
		return minecraft.gui == null ? null : minecraft.gui.getChat();
	}
}
