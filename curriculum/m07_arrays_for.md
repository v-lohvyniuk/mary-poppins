# Arrays and the for loop: going through a statement

**Module id:** m07_arrays_for
**Estimated sessions:** 2 (90-minute sessions)
**Prerequisites:** m06_methods

## Topic
Arrays: a fixed, numbered list of values, numbered from 0. Then the classic `for` loop, which goes through every item: to total them or to count the ones that match a rule. No skipping the first, no running past the end.

## Why it matters
Test code is full of lists: all the rows in a transaction table, all the amounts in an API response. Off-by-one is one of the most common bugs, in test code and in the apps she tests:
- a loop that skips the first item,
- a loop that runs one too far and crashes.

"Index out of bounds" is one of the exceptions she'll see most in real test logs. Interviewers love the classic `for` and "spot the bug" questions.

## Manual-QA bridge
- array ≈ one column of a test-data sheet: a fixed number of rows, each row has a number
- index from 0 ≈ the sheet's rows numbered 0, 1, 2…, so with 3 rows the last row is row 2
- `amounts.length` ≈ "how many rows are in the sheet"
- classic `for` ≈ a test run: "for row 0 up to the last row: do the step, then go to the next row"
- running total ≈ the tally you keep on paper while counting bugs on a board
- a crash with a line number ≈ a bug report that says exactly which step failed

## Key concepts
1. **Arrays: a numbered list, numbered from 0** · interview: yes
   - `int[] steps = {4200, 8100, 600};` is three `int`s in one box.
   - `steps[0]` is the first (4200), and `steps[2]` is the last.
   - `steps.length` is how many (3), with **no `()`**: Strings have `length()`, arrays have `length`.
   - The last item is always `steps[steps.length - 1]`.
   - Asking for `steps[3]` crashes: "Index 3 out of bounds for length 3".
   - At work: test data and API results come as lists. Index out of bounds is a top exception in test logs, and an interview classic.
   - Example idea: a fitness app, steps walked on 3 days. Ask: what is `steps[1]`? What is `steps.length`? Why is `steps[3]` a crash? With 7 days, which index is the last?
   - Picture: `m07_array_indexes.svg` (picture skill). Show it with the example, and again for any "Index N out of bounds" message.
2. **The classic `for` loop, with a running total** · interview: yes
   - `for (int i = 0; i < steps.length; i++) { … steps[i] … }` has three parts:
     - **start** (`i = 0`),
     - **keep going while** (`i < length`),
     - **after each round** (`i++`, which adds 1 to `i`).
   - For a running total: create the box **before** the loop and update the **same box** inside it (`total = total + steps[i];`, the m02 direction of `=`).
   - **Off-by-one:** start at 1 and you skip the first item. Use `<=` instead of `<` and you run one too far and crash.
   - At work: totals and counts over table rows and response items. "Find the off-by-one" is a common interview task.
   - Example idea: total steps over the week, traced in text: she says what `total` is after each round. Then: what changes with `i = 1`?
   - Picture: `m07_loop_tracer.html` (interactive, picture skill): a loop prints a playlist, and she guesses each round (prints, stops, crash) before the real output shows. Try the `i = 1` switch too. **Keep the `<=` switch until after the countRefunds bug hunt** (it shows that bug). Use it again for any off-by-one failure after that. If she slips on `total = total + …` (which box changes), show `m02_assignment_direction.html`.

## Nice to know
- An array has a fixed size: it can't grow. Lists that grow (`ArrayList`) come in m13.

## Exercise
**Files she edits** (in `exercises/src/main/java/com/merrypoppins/m07_arrays_for/`):
- `Statement.java`
- `Totals.java`

**Tests (written by the reviewer, she does not edit):** `StatementTest.java`, `TotalsTest.java` and `RefundsTest.java`, in `exercises/src/test/java/com/merrypoppins/m07_arrays_for/`.
**Run:** `bash scripts/check.sh m07_arrays_for`

**Task:**
1. **Statement** (after concept 1, no loops yet): `firstPayment`, `lastPayment` (must work for any length), `paymentCount`. Each method's comment has a table of examples.
2. **Totals** (after concept 2, use a classic `for`): `totalCents` (a running total; `{}` gives 0) and `countAbove` (**more than** the limit: strict again, m03-007).
3. **Find the bug: `countRefunds`** (after concept 2). The job loop: she reads the failure, not the code first. This method is already written "by a colleague" and has one bug. **Don't hint first.** Ask her to:
   1. run `check.sh`,
   2. read the `RefundsTest` lines out loud: which kind of failure, which file, which line, what message,
   3. open that line,
   4. say what's wrong and fix only that.

   The crash line now points at **her** file (`Totals.java line …`), so this is the real work loop: *output → line → cause → fix*. When it passes, ask what in the output told her where to look.

**Tests with a time limit (given, not taught):** every test stops after 2 seconds, so a loop that never ends fails the test with "timed out" instead of hanging her session.

Before she starts: the starter already passes 2 of 21 tests (the "answer is 0" cases). That's expected, not a mistake.

## Done when
- [ ] `bash scripts/check.sh m07_arrays_for` prints `Result: PASS`
- [ ] Code review by the tutor: no correctness issue left open
- [ ] Arrays (interview: yes): teach-back accepted (now, in /review, or via its `[interview]` card). For example: why the last item is at `length - 1`.
- [ ] Classic `for` (interview: yes): teach-back accepted (now, in /review, or via its `[interview]` card). For example: the three parts, and what goes wrong with `i = 1` or `<=`.
- [ ] Job loop: she found the `countRefunds` bug from the output (which file, which line, which message) before any hint.

## Hints for the tutor
**Code evidence (CLAUDE.md §2 rule 3b).** Both concepts are interview concepts, so they still need the teach-back. Code evidence is noted, but it doesn't replace it. These tests catch the typical mistakes:
- concept 1: `lastPaymentOfTwoPayments` (a fixed index), `firstAndLastAreTheSameForOnePayment` (`a[length]` crash);
- concept 2: `totalOfOnePayment` (`i = 1`), `totalOfThreePayments` (a new box instead of `total`), `countsPaymentsMoreThanTheLimit` (`>=`).

**lastPayment: `ERROR (crashed) … Index 3 out of bounds for length 3`, or right for 3 items but wrong for 2**
- Level 1 (nudge): "With 3 payments, what are their numbers? Which number does the last one have?"
- Level 2 (point): "Numbering starts at 0, so the last index is one less than `length`. And it must work for ANY length, so don't write a fixed number." (Concept 1.)
- Level 3 (pseudo-code): `last = the item at (how many items, minus 1)`

**totalCents: wrong total, or `totalOfOnePayment` gives 0**
- Level 1: "Trace it with {5000} in the loop tracer: what's `i` in the first round?"
- Level 2: "Where does your `i` start? The first box is number 0. And which box does each round update?" (Concept 2.)
- Level 3:
  ```
  total starts at 0, created before the loop
  for i from 0, while i is less than the number of items, add 1 each round
      total becomes total plus the item at i
  return total
  ```

**countAbove: counts exactly the limit**
- Level 1: "Read the rule word by word: *more than*. Is exactly 4000 more than 4000?"
- Level 2: "`>=` = at least, `>` = more than." (m03-007.)
- Level 3: `if the item at i is more than the limit, count it`

**countRefunds (job loop): she asks for help before reading the output**
- Level 1: "What does the first `RefundsTest` line say? Read it to me: which file, which line?"
- Level 2: "'Index 4 out of bounds for length 4': which index doesn't exist? Which part of the `for` decides how far `i` goes?" (Concept 2: `<=` runs one too far.)
- Level 3: `keep going while i is LESS THAN the number of items`

## Common mistakes
(Line numbers depend on her code, so they're shown as `…`.)
- **Index too far** (`amounts[amounts.length]`, or `i <= amounts.length`):
  ```
  [ERROR (crashed)] StatementTest.lastPaymentOfThreePayments [Statement.java line …]
      Index 3 out of bounds for length 3
  ```
  → "ERROR (crashed)" means her code crashed; it didn't just give a wrong answer. "Index 3, length 3": there's no box number 3, because the last is 2. The `[… line …]` is **her** line.
- **Loop starts at 1:** `totalCents({5000}) should be 5000: the first payment counts too ==> expected: <5000> but was: <0>`
- **A new box instead of the running total** (`int newTotal = total + amounts[i];`): `totalCents({1250, 400, 9900}) should be 11550 ... ==> expected: <11550> but was: <0>` → m02: update the SAME box (`m02_assignment_direction.html`).
- **`>=` for "more than":** `countAbove({100, 5000, 9000, 4000}, limit 4000) should be 2: ... ==> expected: <2> but was: <3>`
- **`length()` on an array:** `Statement.java line …: cannot find symbol` → "arrays: `length` without brackets. Strings: `length()`." Each compile error stops ALL modules from building.
- **A fixed last index** (`amounts[2]`): passes for 3 items, then `lastPayment({700, 25}) should be 25: it must work for any length ...` crashes.

## Starter cards
- Q: `int[] fees = {300, 150, 900, 75};` What are `fees.length` and `fees[fees.length - 1]`?
  - 4
  - 75
- Q: `int total = 0; for (int i = 1; i < a.length; i++) { total = total + a[i]; }` with `a = {500, 200}`. What is `total`, and what's the bug?
  - 200
  - it skips the first item: `i` must start at 0
- Q: [interview] arrays: What happens when you read index `a.length` of a Java array, and why?
  - it crashes: ArrayIndexOutOfBoundsException
  - indexes go from 0 to length - 1, so index length doesn't exist
- Q: [interview] for loop: Name the three parts of a classic for loop, and explain what an off-by-one bug is.
  - start, keep-going condition, step after each round
  - one round too few or too many: starting at 1 skips the first item, <= runs past the end
