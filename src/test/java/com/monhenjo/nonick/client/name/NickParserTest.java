package com.monhenjo.nonick.client.name;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NickParserTest {
	@Test
	void decoratedRealNameIsNotANickname() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "[VIP] Steve");
		assertFalse(parsed.nicked());
		assertTrue(parsed.aliases().isEmpty());
	}

	@Test
	void plainRealNameIsNotANickname() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "Steve");
		assertFalse(parsed.nicked());
	}

	@Test
	void displayNicknameIsFound() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "[VIP] xX_Nick_Xx");
		assertTrue(parsed.nicked());
		assertEquals("xX_Nick_Xx", parsed.primary());
		assertTrue(parsed.aliases().contains("xX_Nick_Xx"));
	}

	@Test
	void rewrittenProfileNameIsTheNickname() {
		NickParser.Parsed parsed = NickParser.parse("xX_Nick_Xx", "Steve", "xX_Nick_Xx");
		assertTrue(parsed.nicked());
		assertEquals("xX_Nick_Xx", parsed.primary());
	}

	@Test
	void surnameAfterTheNameIsIgnored() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "Steve [Team Red]");
		assertFalse(parsed.nicked());
	}

	@Test
	void teamTagOutsideBracketsIsIgnored() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "Steve RED");
		assertFalse(parsed.nicked());
	}

	@Test
	void nicknameWithASpaceBecomesAnAlias() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "Not Steve");
		assertTrue(parsed.nicked());
		assertTrue(parsed.aliases().contains("Not Steve"));
	}

	@Test
	void twoNamesAreNotGuessed() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "Alex Taylor");
		assertTrue(parsed.nicked());
		assertEquals(null, parsed.primary());
	}

	@Test
	void allCapsNicknameWithARankPrefixIsFound() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "[VIP] NICK");
		assertTrue(parsed.nicked());
		assertEquals("NICK", parsed.primary());
		assertTrue(parsed.aliases().contains("NICK"));
	}

	@Test
	void allCapsTeamTagAfterTheNameIsStillIgnored() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "[VIP] Steve RED");
		assertFalse(parsed.nicked());
	}

	@Test
	void literalFormattingCodesDoNotBecomeNameTokens() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "§b[MVP§c+§b] §cNick");
		assertTrue(parsed.nicked());
		assertEquals("Nick", parsed.primary());
		assertFalse(parsed.aliases().contains("MVP"));
		assertFalse(parsed.aliases().contains("lMVP"));
	}

	@Test
	void decoratedMultiWordNicknameDropsTheRankPrefix() {
		NickParser.Parsed parsed = NickParser.parse("Steve", "Steve", "§7[VIP] §fNot Steve");
		assertTrue(parsed.nicked());
		assertTrue(parsed.aliases().contains("Not Steve"));
		assertFalse(parsed.aliases().contains("[VIP] Not Steve"));
	}

	@Test
	void formattedProfileAndDisplayDoNotLookLikeANickname() {
		assertFalse(NickParser.parse("§eDoorman", "§eDoorman", "§8[NPC]  §eDoorman").nicked());
		assertFalse(NickParser.parse("§kMPo", "§kMPo", "§8[NPC] §kMPo").nicked());
	}

	@Test
	void pikaRankWordOutsideBracketsIsNotANickname() {
		assertFalse(NickParser.parse("Gamer_Ghost_07", "Gamer_Ghost_07", "§7§lElite§f Gamer_Ghost_07§7").nicked());
		assertFalse(NickParser.parse("TOMZ_PC", "TOMZ_PC", "§7§lTitan§f TOMZ_PC§7").nicked());
		assertFalse(NickParser.parse("TOBZ_PC", "TOBZ_PC", "§7§lChampion§f TOBZ_PC§7").nicked());
	}

	@Test
	void npcDisplayIsRecognised() {
		assertTrue(NickParser.isNpcDisplay("§8[NPC] §eDoorman"));
		assertTrue(NickParser.isNpcDisplay("[npc] q31obxyv"));
		assertFalse(NickParser.isNpcDisplay("§7Gamer_Ghost_07"));
	}

	@Test
	void usernameRules() {
		assertTrue(NickParser.looksLikeUsername("Steve"));
		assertTrue(NickParser.looksLikeUsername("xX_Nick_Xx"));
		assertFalse(NickParser.looksLikeUsername("Not Steve"));
		assertFalse(NickParser.looksLikeUsername("ab"));
		assertFalse(NickParser.looksLikeUsername("this_name_is_too_long"));
	}
}
