# Building and testing

Use **JDK 17, 21, or 25**, available through `JAVA_HOME` or `PATH`. The project uses the included **Gradle 9.8.2 Wrapper** and targets Java 17. The first build needs internet access to download Gradle, JUnit, and Spotless. A separate Gradle installation is unnecessary.

## Build and run

From the repository root, run:

```powershell
# Windows PowerShell
.\gradlew.bat clean build
.\gradlew.bat run
```

```bash
# macOS / Linux
sh ./gradlew clean build
sh ./gradlew run
```

`build` compiles the game, runs the checks below, and creates the JAR and distributions under `build/`. Use `run` to open the game for manual testing.

## IntelliJ IDEA

1. Open the repository folder containing `settings.gradle` as a Gradle project.
2. Set **Project SDK** and **Gradle JVM** to the same JDK (17, 21, or 25), keeping the project language level at **17**. In **Settings → Build, Execution, Deployment → Build Tools → Gradle**, use the **Wrapper** and select **Gradle** for building and running tests.
3. Reload the Gradle project, then select **Invaders - Run** from the run configuration menu. The table below lists the shared configurations for the current tasks.

Gradle uses `src/main/java` and `src/main/resources` for the game, and `src/test/java` and `src/test/resources` for tests. If a shared configuration is missing, run its task from the Gradle tool window.

## Tasks and reports

Run a task with `.\gradlew.bat <task>` on Windows or `sh ./gradlew <task>` on macOS/Linux.

| Task | IntelliJ configuration | Purpose |
| --- | --- | --- |
| `run` | Invaders - Run | Compile and launch the game |
| `build` | Invaders - Build | Compile, run `check`, and package the game |
| `check` | Invaders - Check | Run JUnit tests and Spotless checks |
| `test` | Invaders - JUnit Tests | Run JUnit 6 tests |
| `spotlessCheck` | Invaders - Format Check | Check whitespace without changing files |
| `spotlessApply` | Invaders - Format | Apply whitespace cleanup |

JUnit reports are written to `build/reports/tests/test/index.html`. The records tests leave screenshots in `out/` for manual review.

Spotless checks trailing whitespace, final newlines, LF line endings, and spaces in Java indentation. Use four spaces per Java indentation level.

Gradle discovers JUnit tests automatically. To run one test class, use `test --tests engine.FileManagerTest`. Use `tasks` to list the available tasks.

## CI and local files

[GitHub Actions](../.github/workflows/ci.yml) runs `clean build` with JDK 17 on Windows and Linux for pull requests and pushes to `main`. Available test reports are kept as workflow artifacts for seven days, including on failed builds.

`clean` removes generated files under `build/`. Gradle `run` saves `scores` and `player_assets.properties` in the repository root. Records and achievements are saved in `~/.space-invaders/records-achievements.properties`. Build output, local saves, and personal IDE settings are excluded from Git.
