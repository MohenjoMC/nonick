package com.monhenjo.nonick.client.name;

import com.google.common.collect.ImmutableMultimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SkinNameExtractorTest {
	private static UUID uuid(int version) {
		return new UUID(((long) version) << 12, 1L);
	}

	private static String texture(UUID profileId, String profileName) {
		String json = "{\"profileId\":\"" + profileId + "\",\"profileName\":\"" + profileName + "\"}";
		return Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8));
	}

	private static GameProfile profile(UUID id, String name, UUID textureId, String textureName) {
		Property property = new Property("textures", texture(textureId, textureName));
		PropertyMap properties = new PropertyMap(ImmutableMultimap.of("textures", property));
		return new GameProfile(id, name, properties);
	}

	@Test
	void readsTheEmbeddedAccountFromAMismatchedNickTexture() {
		UUID nickId = uuid(1);
		UUID realId = uuid(4);
		GameProfile profile = profile(nickId, "CoolNick", realId, "RealAccount");

		SkinNameExtractor.TextureInfo info = SkinNameExtractor.texture(profile);
		assertEquals(realId.toString(), info.profileId());
		assertEquals("RealAccount", info.profileName());
		assertTrue(info.hasValidName());
		assertFalse(info.matches(nickId));
		assertTrue(info.matches(realId));
		assertNull(SkinNameExtractor.profileName(profile));
	}

	@Test
	void detectsHypixelNickPresetSkins() {
		assertTrue(NickPresetSkins.isPreset("93c7f2e11863497588a6eb4c50b4adfb", "Tactful"));
		assertTrue(NickPresetSkins.isPreset("45f7a2e6-1781-4b2c-8008-392df7b35f4f", "whatever"));
		assertFalse(NickPresetSkins.isPreset("c09cc21669d641a2ab9030827d7c6d80", "NotKillerMC"));
	}

	@Test
	void strictProfileNameOnlyAcceptsTheOwnersTexture() {
		UUID id = uuid(4);
		GameProfile profile = profile(id, "RealAccount", id, "RealAccount");

		assertEquals("RealAccount", SkinNameExtractor.profileName(profile));
	}
}
