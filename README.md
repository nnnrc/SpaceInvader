# Space Invaders · Team Chanyoung

> Course: Software Development Practices (CSE2024) · 2026-2 · Section 24592 · Final project

This is Team Chanyoung's final project. We continued the Java Space Invaders game that the class built together in the midterm project ([nnnrc/Invaders-SDP-24592](https://github.com/nnnrc/Invaders-SDP-24592)), based on [RobertoIA/Invaders](https://github.com/RobertoIA/Invaders).

For the final project, our nine members worked as one team in this repository. The goal was to practice team collaboration: plan work in Jira, discuss it in Slack, and bring every change into `main` through a pull request with two reviews.

## Team

| Name | Role | GitHub |
| --- | --- | --- |
| Chanyoung Lee | Team Leader (TL): collaboration rules, sprint planning, Level 3 review | [@leechanyoung0710](https://github.com/leechanyoung0710) |
| Sihoon Kim | Collaborator: codebase, build and CI, Level 3 review | [@nnnrc](https://github.com/nnnrc) |
| Hyeonmin Jeon | Teammate | [@oihsie](https://github.com/oihsie) |
| Jaesung Yoo | Teammate | [@jaesung-rtp](https://github.com/jaesung-rtp) |
| Jisuk Byeon | Teammate | [@jisuk24](https://github.com/jisuk24) |
| Taesu Park | Teammate | [@ptsoo0602-dev](https://github.com/ptsoo0602-dev) |
| Eunji Park | Teammate | [@ej040320](https://github.com/ej040320) |
| Lana MANGIN | Teammate | [@LanaMANGIN](https://github.com/LanaMANGIN) |
| Chloé DESCAMPS | Teammate | [@DescampsC](https://github.com/DescampsC) |

Teammates implement features, fix bugs, and review each other's work. See [Roles & Ownership](https://github.com/nnnrc/SpaceInvader/wiki/Roles-and-Ownership) for details.

## How we work

| Tool | What we use it for |
| --- | --- |
| [Jira](https://chanyoung2.atlassian.net/jira/software/projects/SCRUM/boards/1) (`SCRUM`) | Every task is an issue with a priority from P1 to P5, planned in weekly sprints. Issues move automatically when a branch, PR, or merge mentions their key. |
| GitHub | Branches, pull requests, reviews, and CI. The [wiki](https://github.com/nnnrc/SpaceInvader/wiki) holds our rules and guides. |
| Slack | Announcements, daily standups, questions, and bot alerts for PRs, CI, and urgent issues. |

Every change follows the same path:

```
Jira issue (P1–P5)
  └─ Level 1  Author: branch type/SCRUM-n-short-name → pull request (template filled in, CI green)
       └─ Level 2  Peer review: any other teammate approves → "Level 2: OK"
            └─ Level 3  TL or Collaborator approves → merge commit → branch deleted → Jira issue Done
```

- Branch names and PR titles include the Jira key, such as `feat/SCRUM-24-campaign-continue` and `feat: add New Game and Continue to the campaign menu (SCRUM-24)`.
- Each PR covers one Jira issue. Only the TL or the Collaborator merges into `main`.
- Shared records (Jira, GitHub, Slack channels, wiki) are written in English so that every member can read them.

| Wiki page | What it covers |
| --- | --- |
| [Working Agreement](https://github.com/nnnrc/SpaceInvader/wiki/Working-Agreement) | Team rules, decision authority, weekly cycle, response times |
| [Priority Guide](https://github.com/nnnrc/SpaceInvader/wiki/Priority-Guide) | How we choose P1–P5 |
| [Roles & Ownership](https://github.com/nnnrc/SpaceInvader/wiki/Roles-and-Ownership) | Roles and the 3-level review |
| [Review Checklist](https://github.com/nnnrc/SpaceInvader/wiki/Review-Checklist) | What Level 2 and Level 3 reviewers check |
| [Definition of Done](https://github.com/nnnrc/SpaceInvader/wiki/Definition-of-Done) | When an issue counts as done |
| [Git & PR Guide](https://github.com/nnnrc/SpaceInvader/wiki/Git-and-PR-Guide) · [Jira Guide](https://github.com/nnnrc/SpaceInvader/wiki/Jira-Guide) · [Slack Guide](https://github.com/nnnrc/SpaceInvader/wiki/Slack-Guide) | How to use each tool |
| [Setup](https://github.com/nnnrc/SpaceInvader/wiki/Setup) | Setting up the project on your computer |

## What we added

**Gameplay**
- Pause menu during gameplay that freezes game timers and opens the Settings screen (SCRUM-16, SCRUM-31, SCRUM-32)
- Continuous laser weapon on the `L` key (SCRUM-57)
- The ship can carry up to two grenades instead of one (SCRUM-43)
- The remaining enemies speed up evenly as the formation shrinks (SCRUM-15)
- Remaining time of buffs and debuffs in the HUD (SCRUM-18)
- Floating popups for score and item pickups (SCRUM-58)

**Boss**
- Boss health bar and a hit reaction when the boss takes damage (SCRUM-29, SCRUM-30)
- The boss is drawn and hit at three times its size (SCRUM-44)
- Perfect Clear bonus and boss no-damage bonus (SCRUM-52, SCRUM-53)

**Modes**
- Campaign menu with New Game and Continue from the last reached stage (SCRUM-24)
- Endless Mode uses the selected ship, shows enemy speed progression, and gives each enemy type its own movement pattern (SCRUM-26, SCRUM-47, SCRUM-56)

**Ship and menus**
- The Hangar shows the equipped ship and keeps the chosen ship and color between sessions (SCRUM-54, SCRUM-55)
- Menus use the chosen ship color (SCRUM-63)
- Korean and English name input for high scores, up to 10 characters (SCRUM-12)
- How to Play guide for new players and a reset option for control settings (SCRUM-17, SCRUM-25)

**Audio**
- Sound effects for items and buffs, and voice announcements (SCRUM-19, SCRUM-23)

**Project and process**
- PR template with the 3-level review checklist and Jira automation rules (SCRUM-41, SCRUM-48)
- Standard Gradle project layout with all tests on JUnit (SCRUM-28)
- Music credits moved to [CREDITS.md](CREDITS.md) at the repository root (SCRUM-36)

## Controls

| Key | Action |
| --- | --- |
| `←` `→` | Move |
| `Space` | Shoot |
| `G` | Launch a grenade |
| `L` | Fire the continuous laser |
| `Esc` | Pause |

You can change the move and shoot keys in **Settings → Controls**.

## Build and run

- Use JDK 17, 21, or 25. The project targets Java 17 and includes the Gradle Wrapper, so you don't need to install Gradle.
- In IntelliJ IDEA, open the repository as a Gradle project and select **Invaders - Run**.
- From the command line:

```bash
# macOS / Linux
sh ./gradlew run          # start the game
sh ./gradlew clean build  # compile, run tests and format checks, package
```

```powershell
# Windows PowerShell
.\gradlew.bat run
.\gradlew.bat clean build
```

GitHub Actions runs `clean build` with Java 17 on Ubuntu and Windows for every pull request and every push to `main`. See [Building and testing](docs/BUILDING.md) for IDE setup, tasks, and reports.

## Repository layout

| Path | Contents |
| --- | --- |
| `src/main/java` | Game code, by package: `engine`, `screen`, `entity`, `boss`, `level`, `campaign`, `audio`, `hud`, `vfx`, `shop`, `currency`, `records`, `event` |
| `src/main/resources` | Fonts, sounds, and music |
| `src/test/java` | JUnit tests, in the same packages as the game code |
| `docs/` | Build guide and design notes from the midterm project |
| `teams/` | Team documents from the midterm project |
| `.github/` | Pull request template and CI workflow |

## Attribution and Licensing

This course project is based on [RobertoIA/Invaders](https://github.com/RobertoIA/Invaders). The upstream repository does not currently declare an open-source license. This repository therefore does not assert a new open-source license over the upstream code or third-party assets. Any permission or licensing terms confirmed by the relevant rights holders should be documented here before redistribution beyond the permissions provided through GitHub.

The bundled `src/main/resources/font.ttf` is **Space Invaders** by [kylemaoin](https://fontstruct.com/fontstructions/show/282751/space_invaders_9) (© 2010), shared under [Creative Commons Attribution-ShareAlike 3.0](https://creativecommons.org/licenses/by-sa/3.0/). It came from the [official FontStruct download](https://fontstruct.com/fontstructions/download/282751); its font data is unchanged, and its filename was changed from `space-invaders.ttf` to `font.ttf` to match the game's resource lookup. The accompanying [license](src/main/resources/font-license/license.txt) and [readme](src/main/resources/font-license/readme.txt) are included as required by that download. This license applies to the font, not to the upstream game code or other assets. Verify those assets' licenses separately before redistributing them.

Background music and the Galmuri14 font are credited in [CREDITS.md](CREDITS.md), and sound effects in [src/main/resources/audio/sfx/CREDITS.md](src/main/resources/audio/sfx/CREDITS.md).
