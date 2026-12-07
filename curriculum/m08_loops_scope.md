# for-each, while and scope: retries, searches and where boxes live

**Module id:** m08_loops_scope
**Estimated sessions:** 2 (90-minute sessions)
**Prerequisites:** m07_arrays_for

## Topic
Two more loops:
- **for-each**, for "every item, no index needed";
- **`while`**, for "repeat until something changes". Retries and polling are the real-work case.

Then **scope**: a box only exists inside the `{}` where it was created. That decides where a counter, a "largest so far" or a result must be born, and why `return` inside a loop is how you "find the first one".

## Why it matters
- **for-each:** check every status in an API response.
- **`while`:** retry a payment until the bank says OK, or poll until a page has loaded. A `while` that never ends is a test run that hangs in CI.
- **Scope:** "cannot find symbol" is one of the most common compile errors, and "what is variable scope?" is a standard interview question.

## Manual-QA bridge
- for-each ≈ "for every transaction on the screen: check its status", when you don't care about the row number
- `while` ≈ "keep refreshing until the payment shows as PAID": you don't know beforehand how many times
- a `while` that never ends ≈ a retry with no limit, the test that hangs the whole regression run
- scope ≈ a note written inside one test case's precondition box: other test cases can't see it, and it's created fresh every time that test case runs
- `return` inside a loop ≈ "stop the search as soon as you find the first broken row"

## Key concepts
1. **for-each and `while`** · interview: yes
   - for-each reads every item without an index: `for (int day : steps) { … day … }`. Use it when you only need the values.
   - `while (condition) { … }` repeats as long as the condition is true. Use it when you don't know the number of rounds beforehand.
   - Something inside **must change** what the condition checks, or the loop never stops. In the tests that shows as "timed out after 2 seconds".
   - Comparing Strings inside a loop is still `equals`, never `==` (m04).
   - At work: for-each checks every status in a response. `while` retries or polls. An endless loop hangs CI.
   - Example idea:
     - for-each: count the days with more than 8000 steps.
     - `while`: a plant 10 cm tall grows 3 cm a week. How many weeks until it's at least 20 cm? (Trace: 10 → 13 → 16 → 19 → 22, so 4 weeks.)
   - Picture: `m07_loop_tracer.html`, for the habit "say what this round does before you click". Then trace the plant `while` the same way in text.
2. **Scope: a box lives inside its `{}`** · interview: yes
   - A box created inside the loop's `{}` is created **fresh every round** and **doesn't exist after the loop**.
   - So a counter, a running total or a "largest so far" must be created **before** the loop. The same goes for `i`: it exists only inside the `for`.
   - `return` inside a loop ends the whole method at once (m06 concept 1). That's how you "find the first one". After the loop you know nothing was found.
   - "Largest so far" starts with a **real value** from the array (`steps[0]`), not 0. What if every value is negative?
   - At work: "cannot find symbol" is a daily compile error, and interviewers ask "what is variable scope?".
   - Example idea: show `for (…) { int total = 0; total = total + steps[i]; } return total;` and ask her to predict the compiler's answer ("cannot find symbol" at the return line). Then: where should `total` be born?
   - Picture: `m08_scope_boxes.html` (interactive, picture skill): she puts a print line before, inside or after the loop and guesses whether it compiles. Ask: "where can `size` be used, and why not after the loop?"

## Nice to know
- `do { … } while (condition);` runs the body at least once. Rare in test code.
- `break` leaves a loop early, and `continue` skips to the next round. `return` already covers "find the first one" here.

## Exercise
**Files she edits** (in `exercises/src/main/java/com/merrypoppins/m08_loops_scope/`):
- `FailedPayments.java`
- `LargestPayment.java`

**Tests (written by the reviewer, she does not edit):** `FailedPaymentsTest.java`, `RetryTest.java` and `LargestPaymentTest.java`, in `exercises/src/test/java/com/merrypoppins/m08_loops_scope/`, plus the helper `YourMethod.java`, as in m06.
**Run:** `bash scripts/check.sh m08_loops_scope`

**Task:**
1. **FailedPayments** (after concept 1):
   - `countFailed`: **she writes the whole method herself, header included**, like m06. The comment gives Name / In / Out and a table. Use a for-each. This is Task C from her diagnostic, which she couldn't start then, so tell her when it passes. The statuses come "from an API", so `==` fails (m04).
   - `monthsToGoal`: a `while` loop that counts months.
2. **Find the bug: `attemptsUsed`** (after concept 1). The job loop: this "retry until OK" method is already written "by a colleague" and has one bug. **Don't hint first.** Ask her to:
   1. run `check.sh`,
   2. read the `RetryTest` lines out loud. Most say "timed out after 2 seconds", and one says `expected: <1> but was: <0>`.
   3. say what "timed out" means for a `while`,
   4. find what never changes inside the loop, and fix only that.

   Afterwards ask: what would this bug do in a real test suite? (It hangs the run.)
3. **LargestPayment** (after concept 2):
   - `largestCents`: start from the first value, because the values can all be negative.
   - `firstIndexAbove`: `return` the index inside the loop, and `-1` after the loop if nothing was found.

**Tests with a time limit (given, not taught):** every test stops after 2 seconds, so a loop that never ends fails with "timed out" instead of hanging her session.

Before she starts: the starter already passes 2 of 21 tests (the "answer is 0" cases). That's expected.

## Done when
- [ ] `bash scripts/check.sh m08_loops_scope` prints `Result: PASS`
- [ ] Code review by the tutor: no correctness issue left open
- [ ] for-each and `while` (interview: yes): teach-back accepted (now, in /review, or via its `[interview]` card). For example: when each one fits, and why a `while` must change its own condition.
- [ ] Scope (interview: yes): teach-back accepted (now, in /review, or via its `[interview]` card). For example: why a counter must be created before the loop.
- [ ] Job loop: she named "the loop never ends" from the timeout output before any hint.

## Hints for the tutor
**Code evidence (CLAUDE.md §2 rule 3b).** Both concepts are interview concepts, so the teach-back is still needed. These tests catch the typical mistakes:
- concept 1: `threeMonthsFromZero` (an endless loop → timeout; `<=` → 4), `countsTheFailedStatuses` (`==` on API text);
- concept 2: `countsTheFailedStatuses` (counter reset every round → 1), `largestWhenAllAreNegative` (`largest = 0`), `exactlyTheLimitIsNotAbove` (`>=`).

**countFailed: "has no method countFailed(String[]) yet" / "inputs don't match"**
- Level 1: "Read the comment's Name / In / Out again, like in m06. What type goes in?"
- Level 2: "A list of Strings is `String[]`, with the square brackets." (m07 concept 1 + m06 concept 1.)
- Level 3: `static  int  countFailed ( String[] statuses ) { … }`

**countFailed: `expected: <2> but was: <0>`**
- Level 1: "Your loop runs, but never counts. How are you comparing each status with FAILED?"
- Level 2: "The statuses come from the API. Which way of comparing text works for that?" (m04: `equals`.)
- Level 3:
  ```
  failed starts at 0, before the loop
  for every status in statuses
      if status has the same letters as "FAILED", add 1 to failed
  return failed
  ```

**countFailed: `expected: <2> but was: <1>` (counter reset every round)**
- Level 1: "How many times is the line that sets `failed` to 0 run?"
- Level 2: "A box created or reset inside `{}` starts again every round." (Concept 2, show `m08_scope_boxes.html`.)
- Level 3: `create the counter once, before the loop; inside the loop only add to it`

**monthsToGoal: "timed out after 2 seconds"**
- Level 1: "Your loop never stops. What has to change inside it so that the condition becomes false one day?"
- Level 2: "Each round, the savings must grow by the monthly amount, in the SAME box the condition checks." (Concept 1 + m02 direction of `=`.)
- Level 3:
  ```
  months starts at 0
  while saved is less than the goal
      saved becomes saved plus monthly
      months becomes months plus 1
  return months
  ```

**monthsToGoal: one month too many (`expected: <3> but was: <4>`, or 1 instead of 0)**
- Level 1: "When the savings are exactly the goal, should you save one more month?"
- Level 2: "Look at the `while` condition: `<` or `<=`? 'Keep saving while it's NOT reached yet'."
- Level 3: `while saved is (strictly) less than the goal`

**attemptsUsed (job loop): she asks for help before reading the output**
- Level 1: "Read me the first `RetryTest` line. What does 'timed out' tell you about the loop?"
- Level 2: "The `while` keeps going while `attempt < 3`. Which line inside the loop changes `attempt`?" (Concept 1: something inside must change the condition.)
- Level 3: `after asking the bank, add 1 to attempt, inside the loop`

**largestCents: `largestWhenAllAreNegative` gives 0**
- Level 1: "Is 0 in the array {-500, -1200, -50}? Then where did your 0 come from?"
- Level 2: "The 'largest so far' box starts with a value. Start it with a real value from the array." (Concept 2.)
- Level 3:
  ```
  largest starts as the first item (before the loop)
  for every amount
      if amount is more than largest, largest becomes amount
  return largest
  ```

**Scope: `cannot find symbol` at the `return` line**
- Level 1: "Java says it doesn't know that name on the return line. Where was that box born?"
- Level 2: "A box created inside `{}` disappears at the `}`. Move its birth (the line with the type) before the loop." (Concept 2, `m08_scope_boxes.html`.)
- Level 3: `create the box before the loop; inside the loop only update it`

**firstIndexAbove: `return i` after the loop (cannot find symbol)**
- Level 1: "After the loop has finished, does `i` still exist?"
- Level 2: "Hand back `i` the moment you find it, inside the loop. After the loop, you know nothing was found." (Concept 2.)
- Level 3:
  ```
  for i from 0 to the last index
      if the item at i is more than the limit, return i
  after the loop: return -1
  ```

## Common mistakes
(Line numbers depend on her code, so they're shown as `…`.)
- **`==` on the statuses:** `countFailed({OK, FAILED, OK, FAILED}) from the API should be 2 ==> expected: <2> but was: <0>` → m04, the library-card analogy again.
- **Counter reset every round:** `... should be 2 ==> expected: <2> but was: <1>` → concept 2, `m08_scope_boxes.html`.
- **A loop that never stops:** `threeMonthsFromZero() timed out after 2 seconds` → concept 1: nothing inside the loop changes what the condition checks.
- **`<=` in the while:** `monthsToGoal(saved 0, monthly 10000, goal 30000) should be 3 ... ==> expected: <3> but was: <4>`
- **Largest starts at 0:** `largestCents({-500, -1200, -50}) should be -50: ... 0 is not in the array ==> expected: <-50> but was: <0>`
- **Scope compile errors** (each one stops ALL modules from building):
  ```
  FailedPayments.java line …: cannot find symbol    → counter created inside the loop, used at return
  LargestPayment.java line …: cannot find symbol    → return i after the loop
  ```
- **`String` instead of `String[]` in the header:** `FailedPayments.java line …: for-each not applicable to expression type` → "you can only loop over a list, and `String` is one text, not a list".
- **countFailed header wrong:** the same plain messages as m06 (`FailedPayments has no method countFailed(String[]) yet. Methods found …`).

## Starter cards
- Q: `int n = 1; while (n < 20) { System.out.println(n); n = n * 3; }` How many lines are printed?
  - 3
  - (1, 3, 9; then n is 27 and the loop stops)
- Q: Does this compile? `for (int i = 0; i < 3; i++) { int sum = 0; sum = sum + i; } System.out.println(sum);`
  - no: cannot find symbol sum
  - sum only lives inside the loop's {}
- Q: [interview] loops: When do you use a for-each, a classic for, and a while?
  - for-each: every item, no index needed
  - classic for: you need the index
  - while: number of rounds unknown, repeat until a condition changes
- Q: [interview] scope: What is variable scope in Java? What happens to a variable declared inside a loop body?
  - a variable is visible only inside the {} block where it is declared
  - inside a loop body it is created fresh every round and is gone after the loop
