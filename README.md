# Tetris

A small Java Swing Tetris game. The game uses the arrow keys to move and rotate
pieces, and Space to pause or resume.

## Run the game

From the project root, compile and launch with a JDK:

```sh
mkdir -p out
javac -d out src/*.java
java -cp out Start
```

## Run the tests

The dependency free game logic test runner can be compiled and run with:

```sh
mkdir -p out/test
javac -d out/test src/*.java test/java/GameLogicTest.java
java -ea -Djava.awt.headless=true -cp out/test GameLogicTest
```

The test runner checks tetromino dimensions and block counts, four-turn
rotations, row collapse, and piece generation without a UI listener. It prints
`GameLogicTest: all tests passed` when successful.
