# Modrinth screenshot gallery

Curated screenshots ready to upload to the Modrinth project gallery:
<https://modrinth.com/mod/nonick>

Upload in the order below. The machine-readable copy with the same order and
captions is in [`modrinth-gallery.json`](modrinth-gallery.json).

| Order | File | Title | Caption |
| --- | --- | --- | --- |
| 1 | [`01-chat-rewrite.png`](01-chat-rewrite.png) | Chat rewrite | The server calls the player xX_Nick_Xx. The NoNick note reports the real account name Player0, and the join message is rewritten to Player0. |
| 2 | [`02-tab-list-rewrite.png`](02-tab-list-rewrite.png) | Tab list rewrite | The same player appears as Player0 in the tab list instead of the nickname xX_Nick_Xx. |
| 3 | [`03-settings.png`](03-settings.png) | Settings screen | The in-game settings screen with General, Where names appear, Detection, and Advanced sections. |
| 4 | [`04-status-command.png`](04-status-command.png) | /nonick status | Shows whether NoNick is on, how many players are using a nickname, and how many UUID answers are cached. |
| 5 | [`05-hypixel-lobby-nametag.png`](05-hypixel-lobby-nametag.png) | Nametags on Hypixel | A player nametag above their head in a live Hypixel lobby, with rank colors and decorations kept. |
| 6 | [`06-hypixel-lobby-tab-list.png`](06-hypixel-lobby-tab-list.png) | Tab list on Hypixel | The Hypixel lobby tab list with ranks, team colors, and prefixes preserved. |
| 7 | [`07-hypixel-lobby-player-nametags.png`](07-hypixel-lobby-player-nametags.png) | Multiple player nametags | Several players in a Hypixel lobby with their nametags drawn cleanly above their heads. |
| 8 | [`08-hypixel-bedwars-ingame.png`](08-hypixel-bedwars-ingame.png) | In-game on Hypixel | Live Hypixel gameplay with the tab list, scoreboard, and player names rendered with NoNick active. |

## Selection notes

- Screenshots 1–4 come from the client gametest and show the synthetic
  `xX_Nick_Xx` -> `Player0` rewrite directly.
- Screenshots 5–8 come from live Hypixel sessions on the 26.3 build.
- No live screenshot of a genuinely revealed nicked player is included: after
  the preset-skin filter there were no revealable live samples. The gametest
  images demonstrate that text.
- Error screens, crash dialogs, skin close-ups, duplicate lobby captures, and
  unrelated server menus were excluded from the full capture set.
