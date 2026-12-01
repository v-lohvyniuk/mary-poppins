# Methods: writing your own steps

**Module id:** m06_methods
**Estimated sessions:** 2 (90-minute sessions)
**Prerequisites:** m05_git_basics

## Topic
Writing a whole method yourself from a description: the header (what comes out, the name, what goes in), the body and `return`. Then methods that call other methods, and `void` methods that print instead of handing a value back.

## Why it matters
Every automated test is built from methods: `login(user, pin)`, `openTransferScreen()`, `balanceShouldBe(amount)`. At work nobody gives her the header. She gets a ticket or a test case and has to turn it into a method. Reusing a step instead of copy-pasting it is what keeps a test suite maintainable. Interviewers also ask "what's the difference between `void` and a return type?".

## Manual-QA bridge
- method ≈ a reusable test step ("Log in with valid PIN"), written once, used in many test cases
- the header ≈ the step's card: **Input** (test data) → **Step name** → **Expected output**
- parameters ≈ the test-data columns the step needs. The caller fills them in, **by position**, like columns in a test-data sheet: the first value goes in the first column, whatever its header says
- calling a method ≈ "Precondition: run step *Log in*" instead of copying all the login steps again
- `return` ≈ the step hands its result to the next step
- `void` + `println` ≈ writing a line in the test-run log for a human. Nobody can use it as test data afterwards

## Key concepts
1. **A method header, then a body with `return`**: `static int atmFeeCents(int amountCents) { ... }`. Read it left to right: `static` (magic word for now, m10 explains it), **what comes out** (`int`, `boolean`, `String`), **the name**, **what goes in** in brackets (each input is *type + name*, separated by commas). The body is in `{}`. `return` hands the value back **and ends the method right there**. The type after `return` must match the type before the name. Names say what you get: `isLarge…` / `can…` for a boolean, a noun for a value.
   - Example idea: a cooking app. `static int minutesForEggs(int eggs)` (3 minutes + 1 per egg) and `static boolean isBoiling(int degrees)`. Ask her to point at "what comes out", "the name" and "what goes in" before showing the body.
   - The starter `FeeRules.java` has a written example (`wholeEuros`) with the parts labelled. Point at it.
   - Link to her old struggle (kindly): the box after `return` is what comes out, not a fixed `true` (m03-004).
   - Picture: `m06_method_header.svg` (picture skill). Show it before the snippet, and ask her to name the four parts out loud. Show it again for any "has no method …" test message.
2. **Calling a method: the values go in by position**: `minutesForEggs(4)` runs the method with `eggs = 4` and *becomes* the number it hands back, so you can store it (`int m = minutesForEggs(4);`) or use it right away (`minutesForEggs(4) + 2`). A method can call another method in the same class: write a rule once, use it everywhere. **The names in the brackets don't matter to the caller, only the order.** `pricePerPerson(int total, int people)` called as `pricePerPerson(4, 100)` gives total = 4 and people = 100. Wrong, and Java won't complain (both are `int`).
   - Example idea: `static int totalMinutes(int eggs) { return minutesForEggs(eggs) + 2; }` (2 minutes to peel). Then the order trap with `pricePerPerson`. Ask: "what's in `total`?".
   - Tie to her m04 struggle "input vs fixed text": a parameter is the box the caller fills, a new value each time. A literal in quotes is the same every time.
   - Picture (draw it, no ready-made one): the call `pricePerPerson(4, 100)` on top, the header `pricePerPerson(int total, int people)` below, two arrows going straight down by position: 4 → total, 100 → people. Ask: "is that what the caller meant?"
3. **`void`: a method that does something but hands nothing back**: `static void announce(String dish) { System.out.println("Dinner: " + dish); }`. `void` means "nothing comes out", so there's no `return value;` and you can't store its result. **Printing is not handing back**: `println` shows a line to a *person*. `return` gives a value to the *code that called it*, so a test can check it. Most methods in test code hand back. `void` is for actions: log a line, click a button.
   - Example idea: `announce("soup")` prints `Dinner: soup`, vs `static String menuLine(String dish)` that hands back `"Today: " + dish` and prints nothing. Ask: "which one can you put in a box? which one can a test check?".
   - Picture (draw it, no ready-made one): two methods side by side. `announce` has an arrow out to a "console / a person reads it" box. `menuLine` has an arrow back to a "the caller's box" box that a test checks. One question: "which arrow can a test follow?"

## Exercise
**Files she edits** (in `exercises/src/main/java/com/merrypoppins/m06_methods/`):
- `FeeRules.java`
- `TransferCosts.java`
- `StepLog.java`

**Tests (written by the reviewer, she does not edit):** `FeeRulesTest.java`, `TransferCostsTest.java`, `StepLogTest.java` in `exercises/src/test/java/com/merrypoppins/m06_methods/` (plus the helper `YourMethod.java`, see below)
**Run:** `bash scripts/check.sh m06_methods`

**New this module: she writes the whole method, header included.** Each comment in the starter gives the Name, In (type and name of each input, in order) and Out (the type). The file has `// TODO: write the method … here` where each method goes. Methods go **inside the class's `{}`**, **next to** each other, never inside another method.

**How the tests find her methods (given, not taught):** the tests look her method up by name and types through a helper, `YourMethod.java`. So the project compiles before she writes anything, and a wrong header gives a plain message instead of a compile error. For example: `FeeRules has no method atmFeeCents(int) yet. Methods found in FeeRules: wholeEuros(int), atmFee(int).` She never needs to open the helper. The test name and message are enough.

**Task:**
1. **FeeRules** (after concept 1): write `atmFeeCents` (2%, multiply first: m02), `isLargeTransfer` (**more than** 100000: strict, see m03-007), `maskedCard` (`"**** " + lastFour`: m04).
2. **TransferCosts** (after concept 2): `feeCents` (1%, at least 50: re-assignment inside an `if`, m02/m03), then `totalCostCents` and `canAfford`, which must **call** `feeCents` / `totalCostCents` instead of repeating the rule. `canAfford(balanceCents, amountCents)`: the order of the inputs matters.
3. **StepLog** (after concept 3): `logStep` and `logResult` are `void` and **print**. `stepLine` **hands back** a String and prints nothing.

Before she starts: all 25 tests fail at first, each with "has no method … yet". That's expected: there's nothing written yet. Suggest she runs check.sh after **each** method. The number of passing tests going up is the progress bar.

## Done when
- [ ] `bash scripts/check.sh m06_methods` prints `Result: PASS`
- [ ] In review: `totalCostCents` calls `feeCents`, and `canAfford` calls `totalCostCents` (or `feeCents`). No copy of the 1% rule. The tests can't see this, so the tutor checks it.
- [ ] She can name the three parts of a header (what comes out, name, what goes in) on a header she hasn't seen before (teach-back accepted)
- [ ] She can say the difference between `void` + `println` and `return`, in her own words

## Hints for the tutor
**"has no method … yet" / "inputs don't match" / "Did you mean it?"**
- Level 1 (nudge): "The test is looking for a method with an exact name and inputs. Read the message: what does it look for, and what did it find?"
- Level 2 (point): "Compare your header with the comment, letter by letter: the name (capitals count), the type of each input, and their order." (Concept 1.)
- Level 3 (pseudo-code):
  ```
  static  <the type from "Out">  <the name from "Name">  ( <type> <name> , <type> <name> )  {
      work out the answer into a box
      return the box
  }
  ```

**atmFeeCents: `expected: <51> but was: <50>`**
- Level 1: "Which do you do first, divide or multiply? Remember Fees in m02."
- Level 2: "`int` division cuts off the decimals. Dividing 2550 by 100 first loses the 50." (m02 concept 3.)
- Level 3: `fee = amount times 2, THEN divided by 100`

**isLargeTransfer: `isLargeTransfer(100000) should be false`**
- Level 1: "Read the rule word by word: *more than* 100000. Is exactly 100000 more than 100000?"
- Level 2: "`>=` means 'at least'. `>` means 'more than'." (m03 concept 1, card m03-007.)
- Level 3: `large = amount is more than 100000 (strictly)`

**feeCents: `feeCents(2000) should be 50`**
- Level 1: "1% of 2000 is 20. What does the rule say happens then?"
- Level 2: "Work out the 1% into a box first. Then, only if that box is too small, put 50 in the same box." (m02 re-assignment + m03 `if`.)
- Level 3:
  ```
  fee = amount divided by 100
  if fee is less than 50
      fee becomes 50
  return fee
  ```

**totalCostCents / canAfford: works, but repeats the rule** (green tests, review point)
- Level 1: "If the bank changes the fee to 2% tomorrow, how many places would you have to change?"
- Level 2: "You already wrote a method that knows the fee. Call it with the amount." (Concept 2.)
- Level 3: `total = amount + (the fee method, called with the amount)`

**canAfford: `canAfford(balance 100000, amount 1000) should be true`, but it's false**
- Level 1: "Which value lands in which box? Look at the order in your header and in the comment."
- Level 2: "The test calls `canAfford(100000, 1000)`: the FIRST value is the balance. If your header lists amount first, the amount box gets 100000." (Concept 2: by position, not by name.)
- Level 3: `header: balance first, then amount. answer = balance is at least the total cost of the amount`

**StepLog: "should be void" / "declared void (it hands nothing back)" / `stepLine should print nothing`**
- Level 1: "Read the 'Out' line in the comment. Should this method print, or hand back?"
- Level 2: "`void` = prints, no `return value`. A type like `String` = `return` the text and don't print." (Concept 3.)
- Level 3: `stepLine: glue "Step ", the number, ": ", the step, and return it` / `logResult: if passed print "PASS: " + name, else print "FAIL: " + name`

## Common mistakes
(Line numbers depend on her code, so they're shown as `…`.)
- **Name typo or wrong capitals**:
  ```
  [FAILED] FeeRulesTest.atmFeeIsTwoPercent [FeeRulesTest.java line 10]
      FeeRules has no method atmFeeCents(int) yet. Methods found in FeeRules: wholeEuros(int), atmFee(int), ...
  StepLog has no method logResult(String, boolean). Did you mean it? Yours: logresult(String, boolean). Capitals count in names.
  ```
  → "The test is a strict reader: one letter different = a different method." (Careful-reading habit, X08.) The `line 10` points into the test file, not her code. Ignore it here.
- **Wrong input type or order**: `TransferCosts has a method called feeCents, but its inputs don't match. Yours: feeCents(double). The test needs: feeCents(int).`
- **Forgot `static`**: `isLargeTransfer must start with the word static (for now, every method does).`
- **Prints instead of handing back (or the other way round)**:
  ```
  stepLine should hand back a String, but yours is declared void (it hands nothing back). Printing is not handing back.
  logStep should be void: it PRINTS and hands nothing back. Yours is declared to hand back String.
  ```
  → Concept 3. Ask: "who reads a printed line? who receives a returned value?"
- **Inputs in the wrong order** (compiles, wrong answers): `canAfford(balance 100000, amount 1000) should be true: ... ==> expected: <true> but was: <false>` → concept 2, the `pricePerPerson(4, 100)` trap.
- **Forgot the fee in canAfford**: `canAfford(balance 2000, amount 2000) should be false: the amount fits, but amount + fee is 2050 ==> expected: <false> but was: <true>`
- **Repeated the 1% rule without the minimum**: `totalCostCents(2000) should be 2050: amount 2000 + the minimum fee 50 ==> expected: <2050> but was: <2020>` → "Your total has its own copy of the rule, and the copy forgot the minimum. That's exactly why we call the method instead."
- **Hard-coded answer**: `maskedCard("0042") should show the digits it was given: 0042 ==> expected: <**** 0042> but was: <**** 1234>` → the m04 "input vs fixed text" struggle: use the parameter.
- **Compile errors from headers** (each one stops ALL modules from building):
  ```
  FeeRules.java line …: missing return statement                         → the body never says return
  FeeRules.java line …: invalid method declaration; return type required → no type before the name
  FeeRules.java line …: <identifier> expected                            → an input without its type: (amountCents)
  FeeRules.java line …: missing method body, or declare abstract         → a ; at the end of the header line
  TransferCosts.java line …: '.class' expected                           → a type inside a CALL: feeCents(int amountCents)
  ```
  → Types go in the **header** only. When **calling**, pass just the value or box: `feeCents(amountCents)`. Several messages from one mistake: fix the first one.

## Starter cards
- Q: In `static boolean isAdult(int age)`, what comes out, what is the name, what goes in?
  - out: a boolean
  - name: isAdult
  - in: one int, called age
- Q: What does `return` do?
  - hands the value back to the code that called the method
  - ends the method right there
- Q: `static int share(int total, int people)` is called as `share(4, 100)`. What is in `total`?
  - 4: values go in by position, not by name
  - so people is 100, which is probably a bug
- Q: Why call `feeCents(amount)` instead of writing the 1% rule again?
  - the rule lives in one place
  - if it changes, you change one method, and copies can't drift apart
- Q: What is the difference between `println` and `return`?
  - println shows a line to a person, and the code gets nothing
  - return hands a value to the caller, so it can be stored or checked by a test
- Q: What does `void` mean before a method name?
  - the method hands nothing back
  - no `return value;`, and you can't store its result
- Q: When you CALL a method, do you write the types? `feeCents(int amount)` or `feeCents(amount)`?
  - just the value or box: `feeCents(amount)`
  - types belong only in the header
