# Exercise: Errors and Exceptions

Exercise code for the lesson **Exercise: Errors and Exceptions** in the Java Full-Stack Bootcamp on [ask-codey.com](https://www.ask-codey.com).

Build-It Pizzeria's order system is broken in every way a program can break. You fix it in four parts, one file each, in `src/main/java`:

| Part | File | What's wrong |
|---|---|---|
| 1 | `Receipt.java` | three compile errors: nothing runs until they're fixed |
| 2 | `Kitchen.java` | four logic errors: it runs, and gives wrong answers |
| 3 | `SafeOrders.java` | five methods that stop with an exception on bad input |
| 4 | `OrderRules.java` | three methods that should refuse bad orders by throwing |

The comment above each method says what it should do, with examples.

## Run it

```bash
java src/main/java/Main.java
```

In IntelliJ IDEA, open this folder as a project (choose the `pom.xml` file if it asks), then click the green **Run** arrow beside `main` in `Main.java`. `Main.java` isn't tested: use it to try your methods and to add debug print lines.

## Check your work

```bash
./mvnw test
```

On Windows in PowerShell, write `.\mvnw test` instead. The first run downloads Maven, so it takes a minute.

In IntelliJ IDEA, right-click the `src/test/java` folder and choose **Run 'All Tests'**.

At first nothing runs at all: `Receipt.java` doesn't compile, so neither do the tests. Maven reports a compile error like this:

```text
[ERROR] /…/src/main/java/Receipt.java:[28,99] ';' expected
```

Your own folder's path stands where the `…` is. Maven writes javac's message in its own way: `[28,99]` means line 28, column 99. Fix the first error, run the tests again, and read the next one. Once Part 1 compiles, every test runs, and each method you fix turns its tests green. A failing test's name says the values it used and what it expected, such as *Part 2: 5 guests eat 15 slices, more than 1 pizza: pizzasFor(5) is 2*.

## The rules

- Fix each method in its own file. Don't change the tests.
- Part 2: work out the right answer by hand first, then find the first wrong value with print lines or the debugger.
- Part 3: catch an exception only where the comment says to. Where one comparison sees the problem coming, check with an `if`.
- Part 4: throw `IllegalArgumentException` with exactly the message the comment gives.

## Hand it in

When it works, push your solution to a public repo of your own on GitHub, then paste that repo's address into **Submit your exercise** on the lesson page at [ask-codey.com](https://www.ask-codey.com). That's what completes the lesson. The lesson page shows the Git commands, step by step.
