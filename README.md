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
