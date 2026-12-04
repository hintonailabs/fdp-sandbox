# FDP Sandbox

Practice repository for the CRT mentor program. Use it to learn the everyday Git and GitHub workflow that students follow on every ticket: branch, commit, pull request, review, merge.

## Exercise 1: your first pull request (in pairs)

1. Clone the repository:
   `git clone <repo-url>` then `cd fdp-sandbox`
2. Create a branch with your name:
   `git checkout -b add-<your-name>`
3. Open `MENTORS.md` and add one row about yourself.
4. Commit with a clear message:
   `git add MENTORS.md` then `git commit -m "Add <your name> to mentors list"`
5. Push your branch:
   `git push -u origin add-<your-name>`
6. On GitHub, open a pull request. Fill in every section of the template, including **AI Usage** (write "None" if you didn't use AI).
7. Your partner reviews the PR and leaves at least one comment.
8. Fix what your partner asked for, push again, and merge once approved.
9. Pull the latest main: `git checkout main` then `git pull`

## Exercise 2: review a student's pull request

Open the pull request titled **"changes"**. Read it as a mentor would. Write down:

- What is wrong with the pull request itself (title, description, size, AI Usage)?
- What is wrong in the code?
- What would you say to the student first, and what would you leave for them to discover?

## Code in this repository

`src/main/java/com/hinton/portfolio` holds a tiny slice of the Portfolio Manager that students build during the CRT: a `Holding` and a `Portfolio` that tracks buys and average cost.

## Day 2: the Portfolio Manager as a Spring Boot app

Before you start: `git checkout main` then `git pull`. In IntelliJ: File → Open → select the `fdp-sandbox` folder. Wait until the bottom bar finishes loading. You run everything with the green ▶ button. No terminal needed except for Git.

### Three Spring Boot ideas (that's all you need today)
- `@SpringBootApplication` on `PortfolioApplication`: press ▶ here to start the app.
- `@RestController` (`HoldingController`): connects a web address to a Java method.
- `@Service` / `@Configuration` (`PracticeService`, `SampleData`): Spring creates these objects for you and hands them to the controllers.

After any change to the code: stop the app (red ■), then start it again (▶).

### Exercise A: run, change, run
Branch: `git checkout -b day2-<your-name>-holdings`

1. Run `PortfolioApplication`. When the console says "Started PortfolioApplication", open http://localhost:8080/api/holdings
2. In `SampleData.java`, add one more buy of your choice. Work out its average cost on paper first. Restart, refresh the page, and check your answer.
3. Change one quantity to `-5` and restart. The app won't start. Scroll the console to the line starting with `Caused by:` and read it. Change it back.
4. In `Holding.java`, add a method `marketValue(BigDecimal price)` that returns quantity × price.
5. In `HoldingController.java`, remove the two comment markers around the last method. Restart and open http://localhost:8080/api/holdings/INFY/value?price=1700
6. In `HoldingTest.java`, remove the two comment markers around the last test. Run the tests (▶ next to `class HoldingTest`). All three should be green.
7. Commit, push, open a PR.

### Exercise B: fix the student mistakes
All six mistakes are in `src/main/java/com/hinton/portfolio/practice/PracticeService.java`. You don't need to change any other file.

| # | Open this address |
| --- | --- |
| 1 | http://localhost:8080/api/practice/1?line=BUY,10 |
| 2 | http://localhost:8080/api/practice/2 |
| 3 | http://localhost:8080/api/practice/3?quantity=ten |
| 4 | http://localhost:8080/api/practice/4 |
| 5 | http://localhost:8080/api/practice/5 |
| 6 | http://localhost:8080/api/practice/6 |

For each one:
1. Read the "Expected" comment above the method.
2. Open the address and compare. If you see "Internal Server Error", look at the IntelliJ console for the exception.
3. Fix the method, restart, and check again.
4. Commit each fix on its own branch (`git checkout -b fix-mistake<number>-<your-name>`) and open a PR. In the PR description, write one line on *why* the student made this mistake.

### Exercise C: review like a mentor
Open the pull request titled **"Add totalInvested to Portfolio"**. Write review comments the way you would to a student:

- Start with a question, not the answer ("What should this return for 10 shares bought at 100?").
- If that's not enough, point at the line or the concept.
- Don't paste the fixed code.
