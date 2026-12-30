package com.monhenjo.nonick.client.name;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Works out which part of a tab list display name is a nickname.
 *
 * <p>Servers decorate names in many ways: {@code [VIP] Steve}, {@code ~Steve},
 * {@code Steve [Team]}, or just {@code xX_Steve_Xx}. Braced groups are treated
 * as decorations, so the text left over is the name the server is actually
 * showing. The real account name is removed from that list before a nickname
 * is chosen.
 */
public final class NickParser {
	private static final Pattern USERNAME = Pattern.compile("^[A-Za-z0-9_]{3,16}$");
	private static final Pattern TOKEN = Pattern.compile("[A-Za-z0-9_]{3,16}");
	private static final Pattern NPC_MARKER = Pattern.compile("\\[\\s*NPC\\s*\\]", Pattern.CASE_INSENSITIVE);

	private static final Set<String> RANK_WORDS = Set.of(
		"ADMIN", "ADMINISTRATOR", "BUILDER", "CHAMPION", "DEFAULT", "DEV", "DEVELOPER",
		"ELITE", "GUEST", "HELPER", "MEDIA", "MEMBER", "MOD", "MODERATOR", "MVP",
		"OWNER", "STAFF", "SUPPORT", "TITAN", "VIP", "YOUTUBE", "YT"
	);

	private NickParser() {
	}

	public record Parsed(String primary, List<String> aliases) {
		public static final Parsed EMPTY = new Parsed(null, List.of());

		public boolean nicked() {
			return primary != null || !aliases.isEmpty();
		}
	}

	public static boolean looksLikeUsername(String value) {
		return value != null && USERNAME.matcher(value).matches();
	}

	/**
	 * @param profileName the name in the player info packet
	 * @param realName    the name from the UUID lookup, or {@code profileName}
	 * @param displayText the plain text of the tab list display name, or null
	 */
	public static Parsed parse(String profileName, String realName, String displayText) {
		String real = realName == null || realName.isBlank() ? profileName : realName;
		String realPlain = stripFormatting(real);
		String profilePlain = stripFormatting(profileName);
		if (displayText == null) {
			return realPlain.equals(profilePlain) ? Parsed.EMPTY : new Parsed(profilePlain, List.of(profilePlain));
		}

		String display = stripFormatting(displayText.strip());
		if (display.isEmpty()) {
			return realPlain.equals(profilePlain) ? Parsed.EMPTY : new Parsed(profilePlain, List.of(profilePlain));
		}

		Set<String> aliases = new LinkedHashSet<>();
		List<String> candidates = new ArrayList<>();
		List<String> allCaps = new ArrayList<>();
		List<String> nameTokens = tokensOutsideBrackets(display);

		for (String token : nameTokens) {
			if (token.equalsIgnoreCase(realPlain) || isRankWord(token)) {
				continue;
			}
			if (isAllCapsDecoration(token)) {
				allCaps.add(token);
				continue;
			}
			aliases.add(token);
			candidates.add(token);
		}

		boolean acceptedAllCaps = false;
		if (candidates.isEmpty() && !TokenReplacer.containsToken(display, realPlain)) {
			// A nickname can be all caps too. Only treat an all-caps token as a
			// decoration when the real name is also somewhere in the display.
			for (String token : allCaps) {
				aliases.add(token);
				candidates.add(token);
				acceptedAllCaps = true;
			}
		}

		// A nickname with a space cannot be a Java account name. Keep the
		// whole name phrase as an alias so chat names that use it can still be
		// rewritten, but do not include rank/bracket decorations.
		if (!candidates.isEmpty()) {
			List<String> phraseTokens = new ArrayList<>();
			for (String token : nameTokens) {
				if (isRankWord(token)) {
					continue;
				}
				if (isAllCapsDecoration(token) && !(acceptedAllCaps && candidates.contains(token))) {
					continue;
				}
				phraseTokens.add(token);
			}
			if (phraseTokens.size() > 1) {
				String phrase = String.join(" ", phraseTokens);
				if (!phrase.equalsIgnoreCase(realPlain)) {
					aliases.add(phrase);
				}
			}
		}

		if (!realPlain.equals(profilePlain)) {
			// The server rewrote the profile name itself. That rewritten value
			// is the nickname shown above the player's head.
			aliases.add(profilePlain);
			String primary = candidates.size() == 1 ? candidates.getFirst() : profilePlain;
			return new Parsed(primary, List.copyOf(aliases));
		}

		if (candidates.isEmpty()) {
			if (aliases.isEmpty() && !TokenReplacer.containsToken(display, realPlain)) {
				// No ASCII name token but the display is not the real name.
				// Keep the whole string so a Unicode nickname can still match.
				return new Parsed(display, List.of(display));
			}
			return aliases.isEmpty() ? Parsed.EMPTY : new Parsed(null, List.copyOf(aliases));
		}

		if (candidates.size() == 1) {
			return new Parsed(candidates.getFirst(), List.copyOf(aliases));
		}

		// More than one plausible name. Do not guess which one is the nickname,
		// but keep them as aliases so a chat name component can still match.
		return new Parsed(null, List.copyOf(aliases));
	}

	/** Returns true when a display name carries a server NPC label. */
	public static boolean isNpcDisplay(String text) {
		String clean = stripFormatting(text);
		return clean != null && NPC_MARKER.matcher(clean).find();
	}

	/** Removes legacy section-sign formatting codes from a display string. */
	public static String stripFormatting(String text) {
		if (text == null || text.indexOf('§') < 0) {
			return text;
		}
		StringBuilder out = new StringBuilder(text.length());
		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);
			if (c == '§' && i + 1 < text.length()) {
				i++;
				continue;
			}
			out.append(c);
		}
		return out.toString();
	}

	/** Returns name-like tokens that are not inside [], (), {}, or <>. */
	public static List<String> tokensOutsideBrackets(String text) {
		List<String> tokens = new ArrayList<>();
		if (text == null || text.isEmpty()) {
			return tokens;
		}

		String clean = stripFormatting(text);
		Matcher matcher = TOKEN.matcher(clean);
		while (matcher.find()) {
			if (bracketDepthAt(clean, matcher.start()) == 0) {
				tokens.add(matcher.group());
			}
		}
		return tokens;
	}

	private static int bracketDepthAt(String text, int index) {
		int depth = 0;
		for (int i = 0; i < index; i++) {
			switch (text.charAt(i)) {
				case '[', '(', '{', '<' -> depth++;
				case ']', ')', '}', '>' -> depth = Math.max(0, depth - 1);
				default -> {
				}
			}
		}
		return depth;
	}

	private static boolean isRankWord(String token) {
		return RANK_WORDS.contains(token.toUpperCase(Locale.ROOT));
	}

	/**
	 * Team tags are often all caps and sit outside brackets, for example
	 * {@code Steve RED}. Do not treat those as a nickname.
	 */
	private static boolean isAllCapsDecoration(String token) {
		return token.length() <= 12 && token.equals(token.toUpperCase(Locale.ROOT));
	}
}
