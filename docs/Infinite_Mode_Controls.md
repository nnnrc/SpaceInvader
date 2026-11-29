# Infinite Mode configured controls

Related issue: #23, item 2 only.

Infinite Mode now reads left, right, and fire actions from `ControlsConfig`,
matching campaign `GameScreen`. The settings menu remains the owner of key
selection and persistence; no second binding store is introduced.

- Without saved mappings: Left arrow, Right arrow, and Space remain the defaults.
- With saved mappings: those configured keys control the ship.
- A/D are no longer unconditional movement aliases. They work when explicitly
  assigned, just as in campaign gameplay.
- Escape remains the fixed exit action. Input-delay, destruction, movement
  boundary, and shooting-cooldown behavior are unchanged.
- Startup countdown changes are outside this PR.

## Regression checks

From the repository root, run:

```sh
./gradlew test --tests screen.InfiniteGameScreenControlsTest
```

The JUnit test installs an in-memory preferences factory in a child JVM to
keep saved player bindings isolated.
It sends key events through the actual `InputManager` and checks default and
remapped movement/fire, disabled old keys, both horizontal boundaries,
destroyed-ship controls, and Escape exit.

Player controls are exercised separately from rendering, through the same
method called by the normal update loop. This is not a full visual playthrough.
For manual verification, remap the three actions in Settings, start Infinite
Mode, check the configured keys and Escape, then restore your preferred mapping.
