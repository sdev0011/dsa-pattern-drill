# DSA Pattern Drill (Java)

194 interview questions organised by pattern: 184 drills across 15 patterns and 46 subpatterns, plus
10 long multi-pattern prompts. Every question file holds **only the question** (as a comment) and an
empty method that throws `TODO`. You write the code. Every question already has JUnit 5 tests.

```
src/main/java/drill/
  p01_two_pointers/README.md                      <- pattern overview: which subpattern when
  p01_two_pointers/s1_opposite/README.md          <- START HERE: idea, loop rules, Java template, trace
  p01_two_pointers/s1_opposite/TwoSumII.java      <- full problem, examples, constraints + empty method
  ...
  p16_long_prompts/PackerSchedule.java            <- 10 long prompts, several methods each
  common/ListNode.java, TreeNode.java              <- helpers for list and tree questions
src/test/java/drill/...                            <- 793 tests, one test class per question
docs/patterns/                                     <- signal, invariant, Java template, trace per subpattern
docs/recognition.md                                <- 15 "name the pattern" stems for the daily warm-up
PLAN.md                                            <- 36-day plan with checkboxes
scripts/Progress.java                              <- writes PROGRESS.md
```

## Requirements

JDK 17 or newer and Maven 3.8+. Open the folder in IntelliJ as a Maven project.

## How tests behave

- A question you have not solved yet still throws `UnsupportedOperationException("TODO")`. Its tests are
  reported as **skipped**, not failed, so `mvn test` stays green while you work through the list.
- As soon as you replace the `throw`, its tests run for real and fail if the answer is wrong.
- Each test has a 10 second limit. A few tests use 100,000-element inputs on purpose, so an O(n^2)
  answer where the question asks for O(n log n) will time out.
- Do not edit the test files. If you think a test is wrong, re-read the CONTRACT in the question comment.

## Daily routine

1. Open `PLAN.md` and find today's day.
2. Warm up: `docs/recognition.md`, 20 seconds per stem.
3. Read the `README.md` inside today's two subpattern folders (idea, loop condition, template, trace).
4. For each drill, before typing, fill the three lines in the question comment:
   pattern / subpattern, invariant, complexity the constraint forces.
5. Write the code, then run its tests:
   ```bash
   mvn test -Dtest=TwoSumIITest        # one question
   mvn test                            # everything
   ```
6. When it passes, apply the MUTATION written in the comment: say which line of your code breaks.
7. Update progress and push:
   ```bash
   java scripts/Progress.java          # rewrites PROGRESS.md
   git add -A
   git commit -m "Day 3: shrink window, exactly-k"
   git push
   ```
   Also tick the boxes for today in `PLAN.md`.

## First push to GitHub

```bash
git init
git add -A
git commit -m "DSA pattern drill: questions and tests"
git branch -M main
git remote add origin https://github.com/<your-user>/dsa-pattern-drill.git
git push -u origin main
```

The included GitHub Actions workflow (`.github/workflows/tests.yml`) runs `mvn test` on every push.

## Conventions

- Problem titles are public names, so you can also find each one on a judge. The inputs here follow
  LeetCode's signatures where one exists; the CONTRACT line in each file is the source of truth.
- Edge direction differs between questions on purpose (Course Schedule is `{course, prereq}`, Parallel
  Courses is `{prev, next}`, the Learning-path prompt is `{before, after}`). Read the contract.
- Long prompt "Learning-path scheduler", third question: the brief said "Kahn rounds popping at most W
  ready modules" gives the minimum number of terms. It does not (which W you pick matters; the general
  problem is NP-hard). Here it is limited to n <= 15 and one test breaks the greedy.
