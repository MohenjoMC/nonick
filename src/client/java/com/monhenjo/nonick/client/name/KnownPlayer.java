package com.monhenjo.nonick.client.name;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/** One player and everything the client has learned about their visible name. */
public final class KnownPlayer {
	private final UUID id;
	private String profileName = "";
	private String displayText;
	private String skinName;
	private boolean skinMatchesId;
	private int uuidVersion = 4;
	private String realName = "";
	private String nick;
	private List<String> aliases = List.of();
	private boolean nicked;
	private boolean lookupDone;
	private boolean lookupMissed;

	public KnownPlayer(UUID id) {
		this.id = id;
		if (id != null) {
			uuidVersion = id.version();
		}
	}

	public UUID id() {
		return id;
	}

	public String profileName() {
		return profileName;
	}

	public String displayText() {
		return displayText;
	}

	public String realName() {
		return realName;
	}

	public String skinName() {
		return skinName;
	}

	public String nick() {
		return nick;
	}

	public List<String> aliases() {
		return aliases;
	}

	public boolean nicked() {
		return nicked;
	}

	public boolean lookupDone() {
		return lookupDone;
	}

	public void markLookupDone() {
		lookupDone = true;
	}

	public void resetLookup() {
		lookupDone = false;
		lookupMissed = false;
	}

	/**
	 * @return true when this update just revealed a name the player had not seen
	 */
	public boolean update(
		String newProfileName,
		String newDisplayText,
		String cachedRealName,
		boolean lookupMissing,
		String newSkinName,
		boolean newSkinMatchesId,
		int newUuidVersion
	) {
		String oldReal = realName;
		boolean wasNicked = nicked;

		profileName = newProfileName == null ? "" : newProfileName;
		displayText = newDisplayText;
		skinName = newSkinName;
		skinMatchesId = newSkinMatchesId;
		uuidVersion = newUuidVersion;
		if (lookupMissing) {
			lookupMissed = true;
		}

		if (cachedRealName != null && !cachedRealName.isBlank()) {
			realName = cachedRealName;
			lookupMissed = false;
		} else if (useSkinName(lookupMissing)) {
			realName = skinName;
		} else {
			realName = profileName;
		}
		recompute();

		if (!nicked) {
			return false;
		}
		if (!wasNicked) {
			return true;
		}
		return !realName.equals(oldReal) && !realName.equals(profileName);
	}

	/**
	 * Called when Mojang has no answer for the UUID. A matching texture name
	 * can fill in an invalid profile name, and a mismatched texture on a
	 * nick-style UUID can name the real account when the player uses their own
	 * skin.
	 *
	 * @return true when this changed the name that will be drawn
	 */
	public boolean lookupFailed() {
		String oldReal = realName;
		lookupMissed = true;
		if (useSkinName(true)) {
			realName = skinName;
		}
		lookupDone = true;
		recompute();
		return nicked && !realName.equals(oldReal);
	}

	/** @return true when the lookup changed what will be drawn */
	public boolean applyLookup(String name) {
		String oldReal = realName;
		if (name != null && !name.isBlank()) {
			realName = name;
			lookupMissed = false;
		}
		recompute();
		return nicked && !realName.equals(oldReal);
	}

	/**
	 * Whether the skin texture can be trusted as the account name.
	 *
	 * <p>A texture whose profile ID matches the player is safe, but its name
	 * may predate a Minecraft account rename, so it is only preferred when the
	 * profile name itself is not a valid username. A mismatched texture can be
	 * a nicked player using their own skin. Version 2 UUIDs are Hypixel NPCs
	 * and cached-lobby placeholders, version 3 UUIDs are offline-mode
	 * accounts, and either can carry somebody else's skin, so they are left
	 * alone. For a version 4 UUID we wait until Mojang says the UUID has no
	 * account, so a real player with a custom skin is not mislabelled.
	 */
	private boolean useSkinName(boolean lookupMissing) {
		if (skinName == null || !NickParser.looksLikeUsername(skinName)) {
			return false;
		}
		if (NickParser.isNpcDisplay(displayText)) {
			return false;
		}
		if (NickPresetSkins.isPreset(null, skinName)) {
			// Hypixel /nick preset skins are shared donor skins, so the
			// texture owner is not the player's account.
			return false;
		}
		if (skinMatchesId) {
			return !NickParser.looksLikeUsername(profileName);
		}
		if (profileName.indexOf('§') >= 0
			|| !NickParser.looksLikeUsername(NickParser.stripFormatting(profileName))) {
			// Server-made NPC profiles carry formatting codes or no real
			// username at all. The skin copied onto them belongs to someone
			// else, so a mismatched texture says nothing about an account.
			return false;
		}
		if (uuidVersion == 2 || uuidVersion == 3) {
			return false;
		}
		if (uuidVersion == 4 && !lookupMissing && !lookupMissed) {
			return false;
		}
		return !skinName.equalsIgnoreCase(profileName);
	}

	private void recompute() {
		NickParser.Parsed parsed = NickParser.parse(profileName, realName, displayText);
		nick = parsed.primary();
		aliases = parsed.aliases();
		nicked = !realName.equals(profileName) || parsed.nicked();
	}

	/**
	 * Finds the alias that appears in {@code visible}. The longest match wins,
	 * so a nickname with a space is preferred over one of its words.
	 */
	public String aliasFor(String visible) {
		if (!nicked || visible == null || visible.isBlank() || visible.equals(realName)) {
			return null;
		}

		Set<String> candidates = new LinkedHashSet<>(aliases);
		if (nick != null) {
			candidates.add(nick);
		}
		if (!profileName.equals(realName)) {
			candidates.add(profileName);
		}
		candidates.remove(realName);

		List<String> ordered = new ArrayList<>(candidates);
		ordered.sort(Comparator.comparingInt(String::length).reversed());
		for (String candidate : ordered) {
			if (TokenReplacer.containsToken(visible, candidate)) {
				return candidate;
			}
		}
		return null;
	}
}
