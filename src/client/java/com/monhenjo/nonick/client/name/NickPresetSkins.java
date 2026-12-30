package com.monhenjo.nonick.client.name;

import java.util.Set;

/**
 * Hypixel preset /nick skins compiled from AntiNick's nickSkins list.
 * When a nicked player uses one of these skins, the texture owner is a
 * random skin donor, not the player's real account, so the texture name
 * must never be used as a reveal.
 */
final class NickPresetSkins {
	private static final Set<String> PROFILE_IDS = Set.of(
		"04b708a335664f2f85ec5eef27d14dad", "0aac1def50fb47dc83f8e669718584de", "14d1318d50244708aaf61a0ea1336ab9", "178f12dac3544f4ab11792d75093cbfc",
		"192521b4efdb425c8931f02a8496e11b", "1a75e3bbb559417695c2f8565c3e003d", "1afaf765b5df4607bf7f65df3ab088a8", "1fc15cea91bb420cad1cd6507f061a72",
		"23f1a59f469b43ddbdb537bfec10471f", "33ebd32bb3394ad9ac670c96c549ba7e", "3e3b139cc6e74b38b54984dceb5b722e", "41d3abc2d749400c9090d5434d03831b",
		"43a8373d64294510a9aab30f5b3cebb3", "45f7a2e617814b2c8008392df7b35f4f", "4716f8cc30cc4c7685c1010bbd0bf459", "4e30f50e7bae43f3afd2a7452cebe29c",
		"4ed823371a2e4bb7a5eabfcffda84957", "56675b2232f04ee089179e9c9206cfe8", "5936d1b43a1c4b0ea160ed7382c61203", "5c7fb78a2d134956a5a53a24d95f5b4f",
		"5f7288f1d0774f1dbe2de946f166f1e6", "641d083dbd0e4ac693d3135b43d4407a", "6458274212484064a4d00e47cec8f72e", "7095645452d94ba29c70d1fa67b8da42",
		"7382ddfbe485455c825f900f88fd32f8", "7514448191e645468c9739a6e3957beb", "78d550539c6d47b3bc566f468c53e80e", "7cf7611dbf6b419db69d2d3cd8751f4c",
		"7da2ab3a93ca48ee83048afc3b80e68e", "7f108b2a6ba5403f95f7d299b96e95bc", "87f38c51a8c742cfa66a815a1e26733b", "880bec0a142c4c4ea2ef9b11b10d5cb7",
		"8c11721ac9f142789a0d822dfc3a1a9a", "918a029559dd4ce6b16f7a5d53efb412", "93c7f2e11863497588a6eb4c50b4adfb", "9d425ab8aff840e59c7753f79289b32e",
		"a6a732666ae24b20ad26b3afdefc6c50", "a77d6d6bac9a4767a1a75566199ebf92", "a90b82b0718544f59ba516d0f6796490", "b0d4b28bc1d74889af0e8661cee96aab",
		"b1c25d4b30d547f8a976fea9e8e5c0c3", "b4f66445c2ee4d93b69483b083b7864b", "b5dde5f82eb34993bc07d40ab5f68623", "b7479bae29c44b23ba56283378f0e3c6",
		"bb7cca71043444128d3089e13bdfab59", "bf357bf407214b7dba042571ec32ca6f", "c1ed97d4d16742c298b581bfdb88a21f", "c55472e52fac4e70a28908f193bd2dda",
		"c98278bcf4c24ec884101534a5b27f75", "ca5873abf4ce4ae1801fef88368e1a16", "cab2885d15164593afb609082e9166e7", "da7465ed29cb4de0934d920174491355",
		"dba2f1156cc2401ba9e9b4d27f7c897d", "dded56e1ef8b40fe8ad162920f7aecda", "de571a102cb848808fe7c9f4496ecdad", "e3b445c847f548fb8c8fa3f1f7efba8e",
		"e62bc04edda84a009afdf6c5ec1c7348", "ed53dd814f9d4a3cb4eb651dcba77e66", "f0b3bdd210484ceeb6a542bfb8a257b2", "f274c4d625044e418efbf06c75b20213",
		"f4788b9e006d440dbd1668cba8bdf284", "fd60f36f58614f12b3cd47c2d855299a"
	);
	private static final Set<String> PROFILE_NAMES = Set.of(
		"08bed5", "2807", "41414141h", "anonimytt",
		"bedwarscutie", "beeveloper", "buggi", "colbybeeee",
		"dancingdoggo_", "dannobanannoxd", "dethrones", "discordapp",
		"dogyczsk_", "doubledeltas", "fancy_ludwig", "februar03",
		"firebyrd88", "goldapfel", "hagora", "hiddus",
		"ho_bot", "hypigsel", "imfattbh", "loy_bloodangel",
		"lugi", "mhf_mineskin", "megakloon", "miculgames",
		"minidiggertest", "mysticgamerman", "pearsoninman", "pickguard",
		"read", "serializable", "showtronic", "skullclientskin6",
		"syleex", "tactful", "terofar", "th3m1s",
		"thanksmojang", "theindra", "tompkin42", "violetskyzz",
		"yaoop", "yeleha", "_justdoit", "_tomatoz_",
		"codename_b", "fgab", "gaia_link", "imtrashsogoez",
		"kareth999", "lala25", "laurencio303", "luxeman",
		"owoender", "roro___", "silentdetruction", "spiderman831",
		"theapiisbad", "yolo_matis"
	);

	private NickPresetSkins() {
	}

	public static boolean isPreset(String profileId, String profileName) {
		if (profileId != null && PROFILE_IDS.contains(profileId.replace("-", "").toLowerCase(java.util.Locale.ROOT))) {
			return true;
		}
		return profileName != null && PROFILE_NAMES.contains(profileName.toLowerCase(java.util.Locale.ROOT));
	}
}
