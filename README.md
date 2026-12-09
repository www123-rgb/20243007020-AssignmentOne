# COMPX202 / Y05853 - Assignment One

CampusLife: a concept companion app for University of Waikato students. The home
screen shows a banner and four image buttons (Facilities, Events, Clubs,
Support); tapping one opens a detail page with the icon, the title and the long
description of that topic.

Built with Android Studio (Empty Views Activity, Java, minimum API 24).

## How it is put together

| Piece | Where |
|---|---|
| Home layout, portrait | `res/layout/activity_main.xml` |
| Home layout, landscape | `res/layout-land/activity_main.xml` |
| Detail layout | `res/layout/activity_detail.xml` |
| Button colours (pressed / normal) | `res/drawable/btn_selector.xml` |
| Topic data | `res/values/array.xml` |
| Colours | `res/values/colors.xml` |

The layout uses only weights, `match_parent` and `wrap_content`, so it stretches
to any screen size and to both orientations - there are no hard-coded dp sizes.
Text uses `textAppearance` from the theme, apart from the banner heading, which
the brief fixes at 40sp.

Each ImageButton carries its position in `android:tag` (0-3). `MainActivity`
passes that integer and the button's `contentDescription` to `DetailActivity`,
which indexes the three arrays from `array.xml` with it. That avoids `if` and
`switch` statements entirely.

## History

The repository is committed part by part (A-I) so that each part of the
assignment has its own commit.
