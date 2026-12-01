# Loops and arrays: working through a list

**Module id:** m07_loops_arrays
**Estimated sessions:** 2–3 (90-minute sessions)
**Prerequisites:** m06_methods

## Topic
Arrays (a fixed, numbered list of values, numbered from 0), and the loops that go through them: the classic `for`, for-each, and `while`. Then **scope**: a box only exists inside the `{}` where it was created.

## Why it matters
Test code is full of lists: all the rows in a transaction table, all the statuses in an API response, retry "until the page has loaded". Off-by-one (a loop that skips the first item or runs one too far) is one of the most common bugs, in test code and in the apps she tests. Interviewers love the classic `for` loop and "what does this print?" questions.

## Manual-QA bridge
- array ≈ one column of a test-data sheet: fixed number of rows, each row has a number
- index from 0 ≈ the sheet's rows numbered 0, 1, 2… (the first row is row 0, so with 3 rows the last row is row 2)
- `amounts.length` ≈ "how many rows are in the sheet"
- classic `for` ≈ executing a test run: "for row 0 up to the last row: do the step, then go to the next row"
- for-each ≈ "for every transaction on the screen: check its status", when you don't care about the row number
- `while` ≈ "keep refreshing until the payment shows as PAID": you don't know how many times beforehand
- scope ≈ a note written inside one test case's precondition box: other test cases can't see it, and it's created fresh every time that test case runs
- running total ≈ the tally you keep on paper while counting bugs on a board

## Key concepts
1. **An array is a numbered list, numbered from 0**: `int[] steps = {4200, 8100, 600};` is three `int`s in one box. `steps[0]` is the first (4200), `steps[2]` is the last. `steps.length` is how many (3): **no `()`** for arrays (Strings have `length()`, arrays have `length`). The last one is always `steps[steps.length - 1]`. Asking for `steps[3]` crashes: "Index 3 out of bounds for length 3".
   - Example idea: a fitness app, steps walked on 3 days. Ask: what is `steps[1]`? What is `steps.length`? Why is `steps[3]` a crash? What if there are 7 days: which index is the last one?
   - Picture: `m07_array_indexes.svg` (picture skill). Show it with the example. Show it again for any "Index N out of bounds" message.
2. **The classic `for` loop**: `for (int i = 0; i < steps.length; i++) { … steps[i] … }`. Three parts: **start** (`i = 0`), **keep going while** (`i < length`), **after each round** (`i++` = add 1 to i). Use it to keep a running total: create the box **before** the loop, update the **same box** inside it (`total = total + steps[i];`, the m02 direction of `=`). **Off-by-one**: start at 1 → you skip the first item. `<=` instead of `<` → you run one too far and crash.
   - Example idea: total steps over the week. Trace it on paper with her: i = 0, 1, 2, and what's in `total` after each round. Then ask: what changes if it says `i = 1`? If it says `i <= steps.length`?
   - Picture: `m07_loop_tracer.html` (interactive, picture skill). Instead of the paper trace: she presses *Next round* and says what `total` will be **before** she presses. Then she switches to `i = 1`, then to `<=`, and says what went wrong each time. Use it again for any off-by-one test failure.
   - If she slips on `total = total + …` (which box changes), show `m02_assignment_direction.svg`.
3. **for-each and `while`**: for-each reads every item without an index: `for (int day : steps) { … day … }`. Use it when you only need the values ("for every day in steps"). `while (condition) { … }` repeats as long as the condition is true. Use it when you don't know beforehand how many rounds. Something inside **must change** the condition, or the loop never stops. (In the tests that shows as "timed out after 2 seconds".)
   - Example idea: for-each: count the days with more than 8000 steps. While: a plant 10 cm tall grows 3 cm a week. How many weeks until it's at least 20 cm? (Trace: 10 → 13 → 16 → 19 → 22, so 4 weeks.)
   - Re-use m04: comparing Strings inside a loop is still `equals`, never `==`.
4. **Scope: a box lives inside its `{}`**: a box created inside the loop's `{}` is created **fresh every round** and **doesn't exist after the loop**. So a running total, a "largest so far", or a counter must be created **before** the loop. The same goes for `i`: it exists only inside the `for`. `return` inside a loop ends the whole method at once (m06 concept 1). Useful for "find the first one".
   - Example idea: show `for (…) { int total = 0; total = total + steps[i]; } return total;` and ask her to predict the compiler's answer ("cannot find symbol" at the return line). Then: where should `total` be born?
   - For "largest": start with the first value, `int best = steps[0];`, not with 0. (What if every value is negative, like temperatures in winter?)
   - Picture (draw it, no ready-made one): nested boxes. The method's `{}` holds `total`, and inside it the loop's `{}` holds `i` and a box created inside the loop. The `return` line sits outside the loop box. Ask: "which boxes can the return line see?"

## Exercise
**Files she edits** (in `exercises/src/main/java/com/merrypoppins/m07_loops_arrays/`):
- `Statement.java`
- `Totals.java`
- `FailedPayments.java`
- `LargestPayment.java`

**Tests (written by the reviewer, she does not edit):** `StatementTest.java`, `TotalsTest.java`, `FailedPaymentsTest.java`, `LargestPaymentTest.java` in `exercises/src/test/java/com/merrypoppins/m07_loops_arrays/` (plus the helper `YourMethod.java`, same as m06)
**Run:** `bash scripts/check.sh m07_loops_arrays`

**Task:**
1. **Statement** (after concept 1, no loops yet): `firstPayment`, `lastPayment` (must work for any length), `paymentCount`.
2. **Totals** (after concept 2, use a classic `for`): `totalCents` (running total, `{}` gives 0), `countAbove` (**more than** the limit: strict again, m03-007).
3. **FailedPayments** (after concept 3):
   - `countFailed`: **she writes the whole method herself, header included** (like m06; the comment gives Name / In / Out). Use a for-each. This is the same task as Task C in her diagnostic, which she couldn't start then. Worth telling her when it passes. The statuses come "from an API", so `==` fails (m04).
   - `monthsToGoal`: a `while` loop that counts months.
4. **LargestPayment** (after concept 4): `largestCents` (start from the first value: the values can all be negative), `firstIndexAbove` (`return` the index inside the loop, `-1` after the loop if nothing was found).

**Tests with a time limit (given, not taught):** every m07 test stops after 2 seconds, so a loop that never ends fails the test with "timed out" instead of hanging her session.

Before she starts: the starter already passes 4 of 32 tests (the "answer is 0" cases). Expected, not a mistake.

## Done when
- [ ] `bash scripts/check.sh m07_loops_arrays` prints `Result: PASS`
- [ ] She can say why the last item is at `length - 1` (teach-back accepted)
- [ ] She can trace a classic `for` loop on paper: the value of `i` and of the running total after each round
- [ ] She can say why the running total must be created before the loop (scope, in her own words)

## Hints for the tutor
**lastPayment: `ERROR (crashed) … Index 3 out of bounds for length 3`, or right for 3 items but wrong for 2**
- Level 1 (nudge): "With 3 payments, what are their numbers? Which number does the last one have?"
- Level 2 (point): "Numbering starts at 0, so the last index is one less than `length`. And it must work for ANY length, so don't write a fixed number." (Concept 1.)
- Level 3 (pseudo-code): `last = the item at (how many items, minus 1)`

**totalCents: wrong total, or `totalOfOnePayment` gives 0**
- Level 1: "Trace it on paper with {5000}: what's `i` in the first round?"
- Level 2: "Where does your `i` start? The first box is number 0." (Concept 2: off-by-one.)
- Level 3:
  ```
  total starts at 0, created before the loop
  for i from 0, while i is less than the number of items, add 1 each round
      total becomes total plus the item at i
  return total
  ```

**countAbove / firstIndexAbove: counts exactly the limit**
- Level 1: "Read the rule word by word: *more than*. Is exactly 4000 more than 4000?"
- Level 2: "`>=` = at least, `>` = more than." (m03-007.)
- Level 3: `if the item at i is more than the limit, count it`

**countFailed: "has no method countFailed(String[]) yet" / "inputs don't match"**
- Level 1: "Read the comment's Name / In / Out again, like in m06. What type goes in?"
- Level 2: "A list of Strings is `String[]`, with the square brackets." (Concept 1 + m06 concept 1.)
- Level 3: `static  int  countFailed ( String[] statuses ) { … }`

**countFailed: `expected: <2> but was: <0>`**
- Level 1: "Your loop runs, but never counts. How are you comparing each status with FAILED?"
- Level 2: "The statuses come from the API. Which way of comparing text works for that?" (m04 concept 3: `equals`.)
- Level 3:
  ```
  failed starts at 0
  for every status in statuses
      if status has the same letters as "FAILED", add 1 to failed
  return failed
  ```

**monthsToGoal: "timed out after 2 seconds"**
- Level 1: "Your loop never stops. What has to change inside it so that the condition becomes false one day?"
- Level 2: "Each round, the savings must grow by the monthly amount, in the SAME box the condition checks." (Concept 3 + m02 direction of `=`.)
- Level 3:
  ```
  months starts at 0
  while saved is less than the goal
      saved becomes saved plus monthly
      months becomes months plus 1
  return months
  ```
  (`saved` can be a new box, copied from `savedCents` before the loop, or `savedCents` itself.)

**monthsToGoal: one month too many (`expected: <3> but was: <4>`, or 1 instead of 0)**
- Level 1: "When the savings are exactly the goal, should you save one more month?"
- Level 2: "Look at the `while` condition: `<` or `<=`? 'Keep saving while it's NOT reached yet'." (Concept 3.)
- Level 3: `while saved is (strictly) less than the goal`

**largestCents: `largestWhenAllAreNegative` gives 0**
- Level 1: "Is 0 in the array {-500, -1200, -50}? Then where did your 0 come from?"
- Level 2: "The 'largest so far' box starts with a value. Start it with a real value from the array." (Concept 4.)
- Level 3:
  ```
  largest starts as the first item (before the loop)
  for every amount
      if amount is more than largest, largest becomes amount
  return largest
  ```

**Scope: `cannot find symbol` at the `return` line**
- Level 1: "Java says it doesn't know that name on the return line. Where was that box born?"
- Level 2: "A box created inside `{}` disappears at the `}`. Move its birth (the line with the type) before the loop." (Concept 4.)
- Level 3: `create the box before the loop; inside the loop only update it`

**firstIndexAbove: `return i` after the loop (cannot find symbol)**
- Level 1: "After the loop has finished, does `i` still exist?"
- Level 2: "Hand back `i` the moment you find it, inside the loop. After the loop, you know nothing was found." (Concept 4 + return ends the method.)
- Level 3:
  ```
  for i from 0 to the last index
      if the item at i is more than the limit, return i
  after the loop: return -1
  ```

## Common mistakes
(Line numbers depend on her code, so they're shown as `…`.)
- **Index too far** (`amounts[amounts.length]`, or `i <= amounts.length`):
  ```
  [ERROR (crashed)] TotalsTest.totalOfThreePayments [TotalsTest.java line 14]
      Index 3 out of bounds for length 3
  ```
  → "ERROR (crashed)" means her code crashed, it didn't just give a wrong answer. "Index 3, length 3": there's no box number 3, the last is 2. The `[… line …]` points to the test's line, not hers (a preview of reading crashes properly in m08).
- **Loop starts at 1**: `totalCents({5000}) should be 5000: the first payment counts too ==> expected: <5000> but was: <0>`
- **`>=` for "more than"**: `countAbove({100, 5000, 9000, 4000}, limit 4000) should be 2: ... ==> expected: <2> but was: <3>`
- **`==` on the statuses**: `countFailed({OK, FAILED, OK, FAILED}) from the API should be 2 ==> expected: <2> but was: <0>` → m04, the library-card analogy again.
- **Loop that never stops**: `threeMonthsFromZero() timed out after 2 seconds` → concept 3: nothing inside the loop changes what the condition checks.
- **`<=` in the while**: `monthsToGoal(saved 0, monthly 10000, goal 30000) should be 3 ... ==> expected: <3> but was: <4>`
- **Largest starts at 0**: `largestCents({-500, -1200, -50}) should be -50: ... 0 is not in the array ==> expected: <-50> but was: <0>`
- **Scope compile errors** (each one stops ALL modules from building):
  ```
  Totals.java line …: cannot find symbol            → total created inside the loop, used at return
  LargestPayment.java line …: cannot find symbol    → return i after the loop
  ```
- **`length()` on an array**: `Statement.java line …: cannot find symbol` → "arrays: `length` without brackets. Strings: `length()`."
- **`String` instead of `String[]` in the header**: `FailedPayments.java line …: for-each not applicable to expression type` → "you can only loop over a list, and `String` is one text, not a list".
- **countFailed header wrong**: same plain messages as m06 (`FailedPayments has no method countFailed(String[]) yet. Methods found …`).

## Starter cards
- Q: An array has 5 items. What is the index of the first and of the last?
  - first: 0
  - last: 4, which is length - 1
- Q: What's the difference between `amounts.length` and `name.length()`?
  - arrays: `length`, no brackets
  - Strings: `length()`, with brackets
- Q: What are the three parts of `for (int i = 0; i < a.length; i++)`?
  - start: i = 0
  - keep going while i < length
  - after each round: i++ (add 1)
- Q: In a loop over an array, what goes wrong with `i <= a.length`?
  - the last round asks for index `length`, which doesn't exist
  - it crashes: index out of bounds
- Q: When do you use for-each, and when `while`?
  - for-each: go through every item, no index needed
  - while: repeat until a condition changes, number of rounds unknown
- Q: Why must a running total be created before the loop, not inside it?
  - inside, it's created fresh (0) every round
  - and it doesn't exist after the loop, so you can't return it
- Q: Why start "largest so far" with the first item instead of 0?
  - if every value is negative, 0 would win, but 0 isn't in the list
