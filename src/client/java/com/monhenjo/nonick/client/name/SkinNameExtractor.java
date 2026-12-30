package com.monhenjo.nonick.client.name;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

/**
 * Reads the account name and profile ID that Mojang embeds in a signed skin
 * texture. The texture blob is part of the GameProfile the server sends, so
 * this costs no request.
 *
 * <p>The embedded profile ID normally matches the player's UUID. A server
 * nickname that also replaces the UUID breaks that match, but when the player
 * uses their own skin the blob still names the real account. Callers decide
 * whether a mismatched blob is trustworthy; the extractor only reports it.
 */
public final class SkinNameExtractor {
	private SkinNameExtractor() {
	}

	public record TextureInfo(String profileId, String profileName) {
		public boolean matches(UUID id) {
			return id != null && profileId != null
				&& stripDashes(profileId).equalsIgnoreCase(stripDashes(id.toString()));
		}

		public boolean hasValidName() {
			return NickParser.looksLikeUsername(profileName);
		}

		public boolean isPreset() {
			return NickPresetSkins.isPreset(profileId, profileName);
		}
	}

	public static TextureInfo texture(GameProfile profile) {
		if (profile == null || profile.properties() == null) {
			return null;
		}

		for (Property property : profile.properties().get("textures")) {
			TextureInfo info = readTexture(property.value());
			if (info != null && info.profileName() != null && !info.profileName().isBlank()) {
				return info;
			}
		}
		return null;
	}

	/**
	 * Returns the embedded skin name only when the texture belongs to this
	 * profile's UUID. Kept for callers that want the strict, self-owned match.
	 */
	public static String profileName(GameProfile profile) {
		if (profile == null || profile.id() == null) {
			return null;
		}
		TextureInfo info = texture(profile);
		if (info == null || !info.matches(profile.id()) || !info.hasValidName()) {
			return null;
		}
		return info.profileName();
	}

	public static String rawTexture(GameProfile profile) {
		TextureInfo info = texture(profile);
		return info == null ? null : info.profileId() + ":" + info.profileName();
	}

	private static TextureInfo readTexture(String value) {
		try {
			String json = new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
			JsonObject object = JsonParser.parseString(json).getAsJsonObject();
			String profileId = object.has("profileId") ? object.get("profileId").getAsString() : null;
			String profileName = object.has("profileName") ? object.get("profileName").getAsString() : null;
			if (profileId == null || profileName == null || profileName.isBlank()) {
				return null;
			}
			return new TextureInfo(profileId, profileName);
		} catch (Exception ignored) {
			return null;
		}
	}

	private static String stripDashes(String value) {
		return value.replace("-", "");
	}
}
