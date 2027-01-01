package com.monhenjo.nonick.client.name;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KnownPlayerTest {
	private static UUID uuid(int version) {
		return new UUID(((long) version) << 12, 1L);
	}

	@Test
	void presetNickSkinsDoNotRevealDonorAccounts() {
		KnownPlayer v1 = new KnownPlayer(uuid(1));
		assertFalse(v1.update("BrunoHappyNova", "§a BrunoHappyNova", null, true, "Tactful", false, 1));
		assertFalse(v1.nicked());
		assertEquals("BrunoHappyNova", v1.realName());

		KnownPlayer v4 = new KnownPlayer(uuid(4));
		assertFalse(v4.update("TheRedHack", null, null, false, "_JustDoIt", false, 4));
		assertFalse(v4.lookupFailed());
		assertFalse(v4.nicked());
		assertEquals("TheRedHack", v4.realName());
	}

	@Test
	void mismatchedSkinOnANickUuidRevealsTheRealName() {
		KnownPlayer player = new KnownPlayer(uuid(1));
		assertTrue(player.update("CoolNick", null, null, false, "RealAccount", false, 1));
		assertTrue(player.nicked());
		assertEquals("RealAccount", player.realName());
		assertEquals("CoolNick", player.nick());
		assertTrue(player.aliasFor("CoolNick joined") != null);
	}

	@Test
	void mismatchedSkinOnAVersion4UuidWaitsForAMissingLookup() {
		KnownPlayer player = new KnownPlayer(uuid(4));
		assertFalse(player.update("CoolNick", null, null, false, "RealAccount", false, 4));
		assertFalse(player.nicked());
		assertEquals("CoolNick", player.realName());

		assertTrue(player.lookupFailed());
		assertTrue(player.nicked());
		assertEquals("RealAccount", player.realName());

		// A later scan sees the cached missing answer and keeps the reveal.
		assertFalse(player.update("CoolNick", null, null, true, "RealAccount", false, 4));
		assertEquals("RealAccount", player.realName());
		assertTrue(player.nicked());
	}

	@Test
	void aRealAccountLookupWinsOverAMismatchedSkin() {
		KnownPlayer player = new KnownPlayer(uuid(4));
		assertTrue(player.update("CoolNick", null, "RealAccount", false, "SkinDonor", false, 4));
		assertTrue(player.nicked());
		assertEquals("RealAccount", player.realName());
	}

	@Test
	void npcAndOfflineUuidsDoNotUseMismatchedSkins() {
		KnownPlayer npc = new KnownPlayer(uuid(2));
		assertFalse(npc.update("k29x", null, null, true, "NotKillerMC", false, 2));
		assertFalse(npc.nicked());
		assertEquals("k29x", npc.realName());

		KnownPlayer offline = new KnownPlayer(uuid(3));
		assertFalse(offline.update("CoolNick", null, null, true, "RealAccount", false, 3));
		assertFalse(offline.nicked());
		assertEquals("CoolNick", offline.realName());
	}

	@Test
	void mismatchedSkinOnAVersion4NpcDoesNotRevealOrCountAsNicked() {
		KnownPlayer player = new KnownPlayer(uuid(4));
		assertFalse(player.update("q31obxyv", "[NPC] q31obxyv", null, false, "JustThiemo", false, 4));
		assertFalse(player.nicked());
		assertEquals("q31obxyv", player.realName());
		assertFalse(player.lookupFailed());
		assertFalse(player.nicked());
		assertEquals("q31obxyv", player.realName());
	}

	@Test
	void npcProfileWithFormattingCodesIgnoresAMismatchedSkin() {
		String profile = "§l§r§k§6§f§o§1§6";
		KnownPlayer npc = new KnownPlayer(uuid(4));
		assertFalse(npc.update(profile, profile, null, false, "SoloWS2", false, 4));
		assertFalse(npc.lookupFailed());
		assertFalse(npc.nicked());
		assertEquals(profile, npc.realName());

		String digits = "§f§1§5§e§1§2§r§8";
		KnownPlayer other = new KnownPlayer(uuid(4));
		assertFalse(other.update(digits, digits, null, false, "MantriXxD", false, 4));
		assertFalse(other.lookupFailed());
		assertFalse(other.nicked());
		assertEquals(digits, other.realName());
	}

	@Test
	void matchingSkinIsOnlyUsedWhenTheProfileNameIsNotAUsername() {
		KnownPlayer broken = new KnownPlayer(uuid(4));
		assertTrue(broken.update("§kNick", null, null, false, "RealAccount", true, 4));
		assertTrue(broken.nicked());
		assertEquals("RealAccount", broken.realName());

		KnownPlayer renamed = new KnownPlayer(uuid(4));
		assertFalse(renamed.update("CurrentName", null, null, false, "OldSkinName", true, 4));
		assertFalse(renamed.nicked());
		assertEquals("CurrentName", renamed.realName());
	}
}
