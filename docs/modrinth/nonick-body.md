NoNick is a client-side Fabric mod for Minecraft 1.21.11 through 26.4.1. It shows the real account name behind a server nickname in nametags, the tab list, chat, and join messages. Everything runs on your screen, so the server never knows what you found.

![NoNick on Hypixel](https://raw.githubusercontent.com/MohenjoMC/nonick/main/docs/modrinth/assets/example.gif)

## Download

Install Fabric API and Cloth Config first. Mod Menu is optional.

| Minecraft | Jar |
| --- | --- |
| 1.21.11 | `nonick-1.1.0+1.21.11.jar` |
| 26.1 | `nonick-1.1.0+26.1.jar` |
| 26.1.1 | `nonick-1.1.0+26.1.1.jar` |
| 26.1.2 | `nonick-1.1.0+26.1.2.jar` |
| 26.2 | `nonick-1.1.0+26.2.jar` |
| 26.3 | `nonick-1.1.0+26.3.jar` |
| 26.4 | `nonick-1.1.0+26.4.jar` |
| 26.4.1 | `nonick-1.1.0+26.4.1.jar` |

The 1.21.11 build needs Java 21. The 26.x builds need Java 25.

## What it does

- Replaces nicknames with real account names in nametags, the tab list, chat, and join messages.
- Reads the account profile that the server sends, then asks Mojang for the owner of a UUID when a server replaces the profile name.
- Caches answers locally and keeps every rewrite on your own client.

<details>
<summary>Server rules</summary>

NoNick only changes your screen. Some servers forbid revealing nicknames or hidden identities. Check the rules before you join.

</details>

<details>
<summary>Limits</summary>

NoNick cannot recover the real name when:

- the server changes the player's UUID and gives the player a random or donor skin
- the server runs in offline mode and rewrites the profile name
- a plugin draws names with armor stands, text displays, or a custom chat format
- the server sends only the nickname in every packet

</details>

<details>
<summary>Privacy</summary>

NoNick sends one HTTPS request per online-mode UUID to Mojang's session server and profile lookup APIs. It sends the UUID and a user agent string, nothing else. Answers are cached locally. Turn off `Check UUIDs with Mojang` to stop the requests.

NoNick does not send chat contents, server addresses, or player names anywhere.

</details>

<details>
<summary>License</summary>

CC0-1.0. See [LICENSE](https://github.com/MohenjoMC/nonick/blob/main/LICENSE).

</details>
