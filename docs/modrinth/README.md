# Modrinth description

Image-first description for the NoNick Modrinth page.

## Default files

| File | Use |
| --- | --- |
| [`nonick-logo.png`](nonick-logo.png) | Top banner, 1600x800, paper background, original NoNick wordmark from the 1.0.0 builds centered |
| [`nonick-features.png`](nonick-features.png) | Feature overview, 1000x5060, Contact Sheet direction |
| [`nonick-body.md`](nonick-body.md) | Ready-to-paste Modrinth body |
| [`nonick-logo.html`](nonick-logo.html) | Source for the top banner |
| [`nonick-features.html`](nonick-features.html) | Source for the feature overview |
| [`assets/`](assets) | Logo mark and screenshots used by the HTML |

## Design directions

All three cover the same topics: Nametags, Chat, Tab list, Commands, key
binds, Server rules, Limits, Privacy, and License.

| Direction | Height | Look |
| --- | --- | --- |
| [`a-field-guide.png`](concepts/a-field-guide.png) | 5035 | Editorial index, serif headline, hairline rules |
| [`b-contact-sheet.png`](concepts/b-contact-sheet.png) | 5060 | Paper photo plates, green offset blocks, light command card |
| [`c-signal-poster.png`](concepts/c-signal-poster.png) | 5142 | Full-bleed screenshots, oversized uppercase headings |

[`concepts/contact-sheet.png`](concepts/contact-sheet.png) shows all three side
by side.

The Contact Sheet direction is the current default in `nonick-features.*`. To
switch, copy the chosen concept HTML and PNG over `nonick-features.html` and
`nonick-features.png`; the body path stays the same.

Every feature poster uses flat fills from the NoNick palette: pure black
`#000000`, paper `#fafaf7`, and green `#00c853`. The logo uses the original
wordmark palette: ink `#0e1310`, paper `#fafaf7`, and green `#00c853`.
There are no gradients.

## Render

```sh
imgtl render docs/modrinth/nonick-logo.html --out docs/modrinth/nonick-logo.png
imgtl render docs/modrinth/nonick-features.html --out docs/modrinth/nonick-features.png
imgtl render docs/modrinth/concepts/a-field-guide.html --out docs/modrinth/concepts/a-field-guide.png
imgtl render docs/modrinth/concepts/b-contact-sheet.html --out docs/modrinth/concepts/b-contact-sheet.png
imgtl render docs/modrinth/concepts/c-signal-poster.html --out docs/modrinth/concepts/c-signal-poster.png
```

The body embeds the PNGs from `main` after they are committed and pushed.
