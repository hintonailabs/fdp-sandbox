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

## Day 3: AI, the database and SQL

Before you start: `git checkout main` then `git pull`. If IntelliJ shows red errors, open the Maven panel and click Reload (the circular arrows). Then run `PortfolioApplication`.

New today, all in the browser:

| What | Address |
| --- | --- |
| Swagger: try every API with a form | http://localhost:8080/swagger-ui.html |
| H2 console: see the database tables | http://localhost:8080/h2-console |

To log in to the H2 console, use JDBC URL `jdbc:h2:mem:portfolio`, user `sa` and an empty password.

Use ChatGPT (free) all day. Every time you use it, ask yourself: *how do I know this answer is right?*

### Exercise D: AI as a tool you check
For each step, copy the code from IntelliJ into ChatGPT.

1. **Explain.** Paste `HoldingController.java` and ask: *"Explain this code to a second-year engineering student."* Is the explanation right? Check one claim by running the app.
2. **Fix vs hint.** Paste `averagePrice()` from `PracticeService` (mistake 5) and ask: *"Fix this."* Then open a new chat, paste it again and ask: *"Don't give me the code. Ask me questions that help me find the bug myself."* Which reply would help a student learn?
3. **Looks right vs is right.** Paste `totalCharges()` (mistake 2) and ask: *"Fix this."* Does ChatGPT use `BigDecimal`, or does it just round the `double`? Is rounding the right fix for money? Do the same with `previewOrder()` (mistake 3): what does its fix return for "ten"? Is that a good message for a user?
4. **Tests from buggy code.** Paste the student's `totalInvested()` from Exercise C and ask: *"Write JUnit tests for this method."* Work out the expected numbers by hand. Do ChatGPT's tests pass on the wrong answer?
5. **The tutor prompt.** Save this prompt. You will give it to every student:
   > I'm learning Java. Don't write the code for me. Ask me questions that lead me to the answer, one at a time. Only show code if I've tried twice and still can't get it.

   Try it now on mistake 4 (`weeklyPrices()`). Did it make you think?
6. **AI Usage.** Write a proper **AI Usage** section for one of your PRs: which tool, what you asked, what you kept, what you changed, and how you checked it.

### Exercise E: follow a request into the database
1. Open http://localhost:8080/api/trades to see all trades loaded from the database.
2. In Swagger, open **POST /api/trades/buy**, click **Try it out**, and buy 10 ITC at 465.25 for investor 4. Click **Execute**.
3. In the H2 console, run `SELECT * FROM trade;`. Is your trade there?
4. Look at the IntelliJ console: you can see the exact SQL the app ran.
5. Stop and restart the app, then run the query again. Where did your trade go? (Hint: `mem` in the JDBC URL.)
6. Try buying `-5` shares, then a stock that doesn't exist (`XYZ`). Which one does Java stop, and which one does the database stop?

### Exercise F: SQL, then SQL with AI
Open `sql/day3-sql-exercises.sql`. Copy one query at a time into the H2 console. **Predict the result first, then run it.**

Then with ChatGPT:
1. **AI writes the report.** Paste the three `CREATE TABLE` statements from `src/main/resources/schema.sql` and ask:
   > Write one SQL query for H2: for every investor and every stock they still hold, show shares held (buys minus sells), average buy price, amount invested in what they still hold, the stock's sector, and the stock's rank in that investor's portfolio by amount invested. Include investors who hold nothing.

   Run its query in the H2 console and compare with Q13. Is Divya there? Does Bhavya's ICICIBANK (bought 20, sold 20) wrongly appear? Are the averages right?
2. **AI explains a mistake.** Paste M2 (`city = NULL`) and ask why it returns no rows. Then paste M4 and ask why the answer is 18.
3. **AI explains a query.** Paste Q11 and ask ChatGPT to explain the `OVER (PARTITION BY … ORDER BY …)` part line by line. Check its explanation against the running totals you see.

### Exercise G: build a feature with AI
Ticket: *Show all trades for one stock, at `GET /api/trades/symbol/{symbol}`.*

1. Branch: `git checkout -b day3-<your-name>-trades-by-symbol`
2. Ask ChatGPT for help. Show it `TradeRepository`, `TradeService` and `TradeController`.
3. Before you paste anything into IntelliJ, read it. Can you explain every line?
4. Check it in Swagger with `INFY` (should be 5 trades) and with `ITC` (should be none, not an error).
5. Raise a PR with an honest AI Usage section.
