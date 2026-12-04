# Learning progress

**Current module:** m05_git_basics
**Current step:** all 5 m05 concepts taught. 31/32: StatusLines, IgnoreRules, GitCounter, PushCheck.pushAdvice pass. Only `canPushNow` (the `&&` of three rules) left, not started. Practical steps 1–4 not done.
**Next session starts with:** quiz (13+ due cards, incl. m05-008, m05-009, m05-010, m03-006 again), then PushCheck `canPushNow` (`&&`, she got the m03-002 card right today), then m05 practical steps / Done-when check
**Sessions so far:** 14

---

## For reviewer
<!-- The tutor adds items here for the lead to look at. Newest first.
     Format: - [ ] YYYY-MM-DD · module · what to look at · why (file/line if relevant)
     The reviewer ticks [x] or deletes items once handled. -->
- [ ] 2026-12-04 · m05_git_basics · reading a spec list "condition -> \"WORD\"": for (ahead 2, behind 3, uncommitted) she answered with the real Git workflow ("pull > add > commit > push"), then the left side ("uncommitted", "there are uncommitted changes") 5 times before the tutor showed it. Her first PushCheck draft counted into an `int` like GitCounter. After a plain 2-column table she wrote the whole chain right in ~5 min. Maybe write specs as a table in future exercises, or a human word on "left = if, right = return".
- [ ] 2026-12-04 · m05_git_basics · quiz: 3 Git cards wrong the day after a good live build (m05-008 "commit is saved in the tray", m05-009 said the change stays on the table after `git add`, m05-010 right reason but "ignored"). Tray vs history (commit) still blurs.
- [ ] 2026-12-04 · m03_conditions · m03-006 wrong a 4th time: "one branch" ✅ but says order matters because "we check fewer conditions" (speed, not a wrong result). Tutor gave the stolen-card example again; in PushCheck she then wrote a correct order-dependent chain.
- [ ] 2026-12-03 · m05_git_basics · live build worked: she predicted `AM` and explained both letters, and gave the `git diff` why after `git add` ("no difference between the table and the tray"). Gaps noted on 11-29/12-01/12-02 look closed in practice; cards will confirm. Note: her diff showed `-hello` / `+hello` because of "No newline at end of file", which can confuse; maybe mention it in the curriculum.
- [ ] 2026-12-03 · m05 / m02 · re-assignment again in GitCounter TODO 1: first `int newCommitsAreAdded = aheadAtStart + newCommits;` (new box), then changed only the right side, also changed `return` to the new box (compile error). Fixed with level-1/2 hints and explained "notPushed still has the start value" herself. Same pattern as Wallet (11-23).
- [ ] 2026-12-03 · m04_strings · quiz m04-003 now wrong 3 times: still says startsWith/contains "give back lines", like a filter, not a boolean. A human moment showing one String → true/false may help.
- [ ] 2026-12-03 · tooling · her macOS Terminal app gets "Operation not permitted" in ~/Desktop (no Files and Folders permission); she used the in-app Terminal panel instead. Earlier her terminal was outside the repo ("not a git repository"). Also she made the throwaway file under exercises/src/main/java/com/merrypoppins/test/; she was told to unstage and delete it, please check it's gone before her commit.
- [ ] 2026-12-02 · m05_git_basics · `MM` order failed 3 times again (quiz m05-003: "git add and git commit"; teach-back: "create > save > change > save" with no `git add` between; "edit twice, no add" → "I add a file to GitHub"). She read `MM` correctly in the interactive picture, and her three-places quiz answer (m05-002) mixed in GitHub/push ("file, local laptop, remote"). The editor "save" vs `git add` and laptop vs GitHub seem to blur. Tutor stopped and suggested a live build in her own repo next session; a human walkthrough may help more.
- [ ] 2026-12-02 · m04_strings / m05 · exact text compare: in IgnoreRules she went `contentEquals` → `contains` (broke `.env.example`) → `==` (tests passed!) → `equals` after level-2 hints. Her why: "== for objects, equals for strings" (partly). Note: IgnoreRulesTest cannot catch `path == ".env"` because the test uses a literal; consider a test with a built String (e.g. `new String(".env")` or concatenation).
- [ ] 2026-12-01 · m05_git_basics · `git diff` after `git add`: not accepted after 3 tries. Predicted the change still shows, then said it stays "on the table" after `git add`. In a live try she reported the right before/after diff, but the why was again just "on table". Same letters → places → actions gap as the 11-29 note.
- [ ] 2026-12-01 · m05_git_basics · she staged a `// practice` comment at the top of IgnoreRules.java (a live demo, at the tutor's request). It will be in the Session 11 commit unless she removes it. Not her exercise work.
- [ ] 2026-11-30 · m05_git_basics · test gap in StatusLinesTest: her first hasUnstagedChanges used `contains(" M") || contains("MM") || contains("AM")` and all StatusLines tests passed. It wrongly returns true for `A  Main.java` (the space + M before the file name). Tutor raised it in review; she named the fix (startsWith) herself and applied it. Consider adding that case.
- [ ] 2026-11-29 · m05_git_basics · reading `git status --short` codes: 3 misses on "what happened to `MM recipe.java`?" She read the 5-line example list as one story (steps in sequence), then answered "git add, git commit", then "git status" for the second edit. Yet minutes earlier she answered the recipe-card question ("edit after putting in tray → on the table") right, and her three-places teach-back was correct. The gap is mapping letters → places → actions. Maybe a different first example: one file, one code at a time, built up live in her own repo.
- [ ] 2026-11-29 · m03_conditions · quiz card m03-006 (else-if order) now wrong 3 times: "one branch" is now right, but "why order matters" is still vague ("because of logic and rules"). A human moment with a real case where order changes the result may help.
- [ ] 2026-11-28 · m04_strings · naming pattern: boolean/vague box names in 3 exercises running (`a`, `number` on 11-27; `statuses`, `currency` in StatusChecks.java:13,25). She declined to rename both times. Maybe worth a short human word on naming as a work habit.
- [ ] 2026-11-28 · m04_strings · module complete. Quiz m03-003 why-part correct for the first time ("= sets false into the box"); m03-007 right boxes AND direction for the first time (used `>=` for "more than": strict vs non-strict is the remaining gap).
- [ ] 2026-11-27 · m04_strings · mentionsRefund: she confused the method's input with the search word. Attempts in `contains(...)`: "broken cup" (copied from the javadoc example), then `description` itself (always true), then a box holding the full example sentence "Partial refund: broken cup", then "refund". Got there with level-1/2 nudges (Ctrl+F analogy, "what text is in all three?"). Worth a human moment on "parameter = data that changes per test, literal = fixed". She then added `toLowerCase()` on the description on her own.
- [ ] 2026-11-27 · m03_conditions · quiz m03-007: answered `dailyLimit > amount` (right boxes, reversed sign) — same direction gap as 11-25. m03-003 why-part again "boolean returns true" (2nd time).
- [ ] 2026-11-26 · m04_strings · "String methods return a NEW String, the original doesn't change" failed teach-back 3 times (thought `raw.trim();` alone changes `raw`; said "name changes" twice). Right after, she wrote normalizeCurrency correctly with no hints, catching each result in a new box, and then said correctly that `input` stays lower case. Same pattern as `!` on 11-24: gets it in code before she can say it. Linked to the `=` direction gap (only `=` changes a box).
- [ ] 2026-11-26 · m03_conditions · quiz m03-003: said `cardBlocked = false` is wrong "because a boolean is true by default" (a new misconception, not the `=`-puts-a-value reason).
- [ ] 2026-11-25 · m03_conditions · recurring pattern: turning a rule sentence into a comparison. In declineReason she first wrote `dailyLimitCents > balanceCents` (limit vs balance, the SAME non-rule as in yesterday's canTransfer, see 11-24 note), then `dailyLimitCents > amountCents` (right boxes, wrong direction), then fixed it with level-2 hints. A human pairing moment on "read the rule, name the two boxes, then the sign" may help.
- [ ] 2026-11-25 · tooling · session_clock again kept the 14:13 start; she actually arrived ~16:02 (clock showed 108 min at "hi"). Real session ~16:02–18:07 (~125 min). CLAUDE.md now says 90-min sessions; she again chose to continue past the wrap-up offer at ~75 min.
- [ ] 2026-11-24 · m03_conditions · test gap in TransferRulesTest: her canTransfer once had `enoughMoney = dailyLimitCents >= balanceCents` (limit vs balance, a non-rule) and `dailyLimit = balanceCents >= amountCents`, and ALL TransferRules tests passed. It wrongly declines a rich customer (balance 100000, amount 1000, limit 50000 → false). Tutor caught it in review and she fixed it; consider adding that test case.
- [ ] 2026-11-24 · process · session length: she asked for 90-min sessions. The m03 curriculum also says "90-minute sessions", but CLAUDE.md says 30–45 min. Please align. Today ran ~286 min on the clock incl. a ~2.5 h break (active ~140 min, estimate); she chose to continue every time a stop was offered.
- [ ] 2026-11-24 · m03_conditions · `!` (NOT) failed teach-back 3 times (said "NOR", then names only, then "none"). She then used `!cardBlocked` correctly on her own in canTransfer. canTransfer needed hint level 3 (pseudo-code "enough AND within limit AND NOT blocked").
- [ ] 2026-11-24 · m02/m03 · `=` direction still recurring: quiz card m02-007 wrong ("don't know" which box changes), predicted `apples` = 9 (thought `=` links boxes), answered `isFull = 3`, and wrote `cardBlocked = false` inside a condition. A human pairing moment on `=` vs `==` would help.
- [ ] 2026-11-24 · git · the merge with origin/main was finished (commit 960b28c; its message accidentally contains Git's `#` help lines). Push first failed with 403 for GitHub user ladybird1; it worked after she was added as a collaborator.
- [ ] 2026-11-23 · m03 · curriculum file missing: m02 is complete, but there is no curriculum/m03_*.md. The next session can only do quiz and revisits until it exists.
- [ ] 2026-11-23 · m02_variables_numbers · Wallet needed hint level 3 (pseudo-code). She tried new variables (startBalance1/2/3, first undeclared, then declared), then wrote `startBalance3 = balance;` (reversed direction of `=`) before getting to `balance = balance - ...`. The direction of `=` and "update the same box" look like the real gap. A human pairing moment on this may help. Final Wallet.java is correct and uses re-assignment.
- [ ] 2026-11-23 · tooling · session_clock again didn't start a new session when she returned (the clock continued from 21:58 on 2026-11-22). See the 2026-11-22 note.
- [ ] 2026-11-22 · tooling · the session_clock hook is unreliable: it didn't start a new session when she returned after the last wrap-up (the clock showed ~1360 min), then reset to a "new session" at 21:58 in the middle of the conversation. Session 2 really started ~21:23, so .session.json started_at (21:58) is too late. Durations in the log are the tutor's estimates.
- [ ] 2026-11-21 · m01_first_program · check.sh gives BUILD PROBLEM: "release version 21 not supported". Maven is running on a JDK older than 21, so no tests can run. /Library/Java/JavaVirtualMachines has jdk-17, temurin-21 and jdk-24, so 21 is installed, but Maven probably picks up 17 (JAVA_HOME?). Please check the JDK / JAVA_HOME setup. UPDATE 22:40: after a session restart the build works (tests run), so this looks resolved. Just confirm the setup is now permanent.
- [ ] 2026-11-21 · m00_sample · progress.md pointed to m00_sample, which has no curriculum file · tutor switched current module to m01_first_program (first file in curriculum/). Please confirm.

## Struggles / revisit
<!-- One row per topic. Update the row instead of adding duplicates.
     Status: open → improving → solid (remove rows that have been solid for 2+ weeks). -->
| Since | Module | Topic | What goes wrong | Cards | Status |
|---|---|---|---|---|---|
| 2026-11-22 | m02_variables_numbers | re-assignment: "current" vs "initial" value; direction of `=` | 11-22: first teach-back said "initial balance". 11-23: quiz card correct, but in Wallet she made new boxes instead of updating `balance` and wrote `x = balance` the wrong way round; needed hint level 3. Got it right in the end. 12-03 GitCounter: new box again (`int newCommitsAreAdded = ...`), then fixed only the right side; level-2 hint → `notPushed = notPushed + newCommits` ✅. 11-24: m02-007 wrong; thought `apples = pears` links the boxes; wrote `cardBlocked = false` in a condition. 11-25: m02-007 correct ("only cups"), m02-002 correct; m03-001 "don't know" although she'd said "= assign, == compare" minutes earlier; no `=`/`==` slips in code. 11-26: m03-001 correct ("= rewrite a box, == compare"); m03-003 why-part wrong ("boolean is true by default"). 11-27: m02-007 correct ("cups changes, plates same"), but m03-003 why-part wrong again ("boolean returns true") right after. 11-28: m03-003 why-part correct ("sets false into the box"), m03-001 correct | m02-002, m02-007, m03-001, m03-003 | improving |
| 2026-11-24 | m03_conditions | `!` (NOT) flips true/false | teach-back: "NOR", then "none"; 3 misses. In code she later wrote `!cardBlocked` correctly on her own. 11-25: quiz correct ("flip the meaning"); used `!cardBlocked` in a draft | m03-002, m03-003 | improving |
| 2026-11-24 | m03_conditions | method computes the answer into a box but returns a fixed `true`/`false` | hasEnoughMoney returned `true`, then `false`, before she returned the box; renamed boxes instead of fixing their content once. 11-25: decide returned `"status"` (the word in quotes) instead of the box; fixed after a level-1 hint (quotes = fixed text). 11-26: quiz m03-004 wrong (answered ">= b", didn't see the `return true`). 11-27: m03-004 correct ("return ok, not true"), m03-008 quotes correct | m03-004, m03-008 | improving |
| 2026-11-25 | m03_conditions | turning a rule sentence into a comparison (which boxes, which direction) | 11-24 canTransfer: limit vs balance. 11-25 declineReason: limit vs balance again, then right boxes but reversed sign; fixed with level-2 hints. 11-27: quiz m03-007 right boxes, reversed sign. 11-28: m03-007 right boxes and direction, but `>=` for "more than" | m03-007 | improving |
| 2026-11-26 | m04_strings | String methods return a new String; the original box doesn't change | predicted `raw` = "Olena" after `raw.trim();`; 3 teach-back misses ("name changes"). Then normalizeCurrency correct with new boxes, no hints, and said `input` stays lower case. 11-27 revisit: predicted `clean` right; first said `city` "will change", after photocopier analogy said "original is unchanged, copy is trimmed" ✅. 11-28: quiz m04-002 wrong ("it cuts spaces", missed that the result is lost). 11-29: m04-002 correct ("creates new string, previous remains the same") | m04-002 | improving |
| 2026-11-27 | m03_conditions | else-if chain: only ONE branch runs (the first true one) | quiz m03-006: "three branches" run. 11-28: "to the first true condition" ✅, but "don't know" why order matters. 11-29: "one branch" ✅, why-order still vague ("logic and rules"); 3rd wrong. Re-explained with bank triage (stolen card checked after "small amount"). 12-01: "one branch" ✅, why vague at first; after a child/senior ticket example she gave the fix ("age > 60 first"); graded correct. 12-04: "one branch" ✅, why = "fewer checks" (speed) ❌ 4th wrong; but wrote a correct order-dependent chain in PushCheck | m03-006 | improving |
| 2026-11-27 | m04_strings | parameter (input box, changes per test) vs fixed text to search for | mentionsRefund: searched for the example text, then for `description` itself, then the full example sentence, before "refund". 11-29: quiz m04-004 correct ("search in text, search for in quotes") | m04-004 | improving |
| 2026-11-29 | m04_strings | startsWith/contains return a boolean; capitals trap | quiz m04-003: got beginning vs anywhere, missed "boolean" and the capitals trap; seemed to read the placeholder "x" as a literal small letter. 11-30: named startsWith + boolean correctly before the exercise, but used `contains` in hasUnstagedChanges (false positive); named the fix herself after level 1 nudges. Card not quizzed. 12-01: beginning/anywhere and capitals trap right, but said they "give back rows" instead of a boolean (wrong). 12-03: m05-006 ✅ (beginning vs anywhere), m04-003 wrong 3rd time ("gives back lines", like a filter) | m04-003, m05-006 | open |
| 2026-11-29 | m05_git_basics | reading `git status --short` codes (1st letter = staging, 2nd = working folder) | 3 misses on `MM`: read the example list as one sequence, then "add, commit", then "git status" as the second edit. Recipe-card version of the same question was right. 11-30: two-column table (tray / table) plus email-attachment analogy worked. First said commit saves the table edit (reversed), then right; teach-back accepted. `AM` missed twice (said ` M`, empty tray), then right with reasons. 12-02: quiz m05-002 wrong (three places = "file, laptop, remote"), m05-003 wrong ("add, commit"); read `MM` right in the picture, but the ORDER (edit → add → edit) failed 3 times; editor save vs `git add` blur. 12-03: quiz m05-005 (AM) ✅, m05-007 (MM commit) ✅, m05-004 wrong (`??` = "added", `A ` unknown). Live build: predicted `AM` and explained both letters ✅ | m05-002, m05-003, m05-004, m05-005, m05-007, m05-012 | improving |
| 2026-12-01 | m05_git_basics | `git diff` shows only what is still on the table (after `git add`: nothing) | 3 misses on the why; right before/after observations in her own repo. 12-03 live: "after git add, nothing, because no difference between the table and the tray" ✅. 12-04: quiz m05-009 ❌ (said the change stays on the table) | m05-009 | improving |
| 2026-12-01 | m05_git_basics | commit (laptop) vs push (GitHub); pull vs push direction | said a commit "sends to repository", then `git pull` sends to GitHub; right after the door analogy. 12-02: push/pull/ahead/behind teach-back accepted (“push sends changes”, reminded: commits only). 12-04: m05-008 push ✅ but commit "saved in the tray" ❌; GitCounter recap "3 after push, still in history" → Outbox analogy → 0 ✅ | m05-008, m05-011 | improving |
| 2026-12-04 | m05_git_basics | reading a spec "condition -> result": left = if, right = return; one answer only | PushCheck: answered with the whole Git workflow, then the left side, 5 misses; first draft counted into an int. After a 2-column table: correct chain, no hints | m05-014 | open |
| 2026-12-01 | m05_git_basics | `.gitignore` exact-name rule | said `notes.txt.old` is ignored by `notes.txt`; then, after a side-by-side compare, said the text is not the same. 12-02: `notes.txt.old` right on first try; sorted all 5 IgnoreRules rules right; but used `contains` for the exact name in code | m05-010 | improving |
| 2026-12-02 | m04_strings | exact text compare: `equals` (same letters), not `==`, `contains` or `contentEquals` | IgnoreRules: `contentEquals` → `contains` → `==` → `equals` with level-2 hints; why: "== for objects, equals for strings" (partly) | m04-006 | open |

---

## Session log (newest first)
<!-- /wrap-up inserts each new session directly BELOW this line. Do not reorder. -->

### Session 14 · 2026-12-04 · 82 min incl. ~3 min break (18:32–19:54) · m05_git_basics
- **Covered:** quiz; GitCounter TODO 2 (`if (pushed)` → `notPushed = 0`) and TODO 3; why line order = story order; PushCheck `pushAdvice` (if / else if chain returning words)
- **Teach-back:** "3 → 0 after push" 🔁 (first said 3 "still in history"; Outbox analogy → 0 ✅). Why laterCommits after the `if`: vague "wrong result" first, then concrete (1,2,true,4 → 0 instead of 4) ✅. Which word comes back for (ahead 2, behind 3, uncommitted): ❌ 5 tries (gave the real Git workflow "pull > add > commit > push", then the left side of the arrow); tutor showed the condition → answer reading; after a plain table she wrote the whole chain right
- **Quiz:** 3/7 (m03-001 ✅, m03-002 ✅, m04-005 ✅; m05-008 ❌ "commit saved in the tray", m05-009 ❌ said `M ` on the table, m05-010 ❌ "notes.txt.old ignored", m03-006 ❌ order = "fewer checks")
- **Exercise:** m05 in progress: 31/32, only `canPushNow` left · highest hint level: 2. GitCounter TODO 2 with level-1/2 nudges (first wrote `notPushed = false`, then `if (pushed == true && aheadAtStart == 0)` with empty body, removed the extra condition herself); TODO 3 no hints; removed `== true` after review. PushCheck first try reused the GitCounter counting pattern (int box, compile error); after the table, correct with no code hints
- **Mood / energy:** focused, kept going; confused on PushCheck spec reading around 50–55 min, recovered well
- **Next:** quiz (incl. m05-008/009/010, m03-006), then PushCheck `canPushNow`, then m05 practical steps / Done-when check

### Session 13 · 2026-12-03 · 104 min incl. ~14 min break (17:52–19:36) · m05_git_basics
- **Covered:** quiz; live build in her repo (new file `??` → `git add` → `A ` → edit → `AM`) with `git diff` before/after `git add`; terminal setup issues (wrong folder, macOS Desktop permission); GitCounter story recap + TODO 1 code
- **Teach-back:** `AM` order ✅ (predicted and explained both letters); `git diff` why 🔁 (partly, then "no difference between the table and the tray" ✅); A vs M after `git add` ✅ ("new file, never edited")
- **Quiz:** 5/7 correct (m05-004 wrong: `??` as "added", `A ` unknown; m04-003 wrong: "gives back lines")
- **Exercise:** in progress, 22/32 (GitCounter TODO 2/3 and PushCheck missing) · highest hint level: 2
- **Mood / energy:** focused and willing; chose to continue past 75 and 89 min; wrapped up at 104
- **Next:** quiz, then GitCounter TODO 2 and 3 (recap "3 → 0 because she pushed"), then PushCheck

### Session 12 · 2026-12-02 · 106 min · m05_git_basics
- **Covered:** quiz; three places revisit with the interactive picture; `.gitignore` teach-back; concept 5 push/pull/ahead/behind; IgnoreRules exercise + review (equals, line breaks); GitCounter story worked out in words (1 → 3 → 0 → 4)
- **Teach-back:** `MM` order (edit → add → edit) ❌ (3 misses, recap given); `.gitignore` first try ✅ (+ exact-name check ✅); push/pull/ahead/behind first try ✅ (nuance: push sends commits); `equals` vs `==` 🔁 partly
- **Quiz:** 5/7 correct (m05-002, m05-003 wrong)
- **Exercise:** in progress, 21/32 (StatusLines + IgnoreRules pass; GitCounter and PushCheck not coded) · highest hint level: 2
- **Mood / energy:** focused, chose to continue past 75 and 100 min; short answers and a ~25 min gap near the end; tired by the end
- **Next:** quiz, then a live `MM` build in her own repo with the `git diff` why, then GitCounter code (recap 1 → 3 → 0 → 4), then PushCheck
### Session 11 · 2026-12-01 · 96 min incl. ~10 min break (17:01–18:37) · m05_git_basics
- **Covered:** she pulled m06/m07 from GitHub herself (merge, no conflict); quiz; concept 3 (commit, `git log`, messages, `git diff`); concept 4 (`.gitignore`, three kinds of rules)
- **Teach-back:** commit vs push: after re-explaining 🔁 · `git diff`: not yet ❌ (3 misses) · `.gitignore`: rule practice done (3 of 4 right, then the exact name after a nudge), teach-back not done
- **Quiz:** 6/7 correct (m03-006 after an example; m04-003 wrong: "rows" instead of boolean)
- **Exercise:** not worked on today (StatusLines done; GitCounter, IgnoreRules, PushCheck not started); tests not run · highest hint level: 0
- **Mood / energy:** willing to continue (said "not yet" to wrapping up twice); some answers covered only part of the question
- **Next:** quiz (13 cards left from 12-01, plus m04-003 and new m05-008 to 010), then `git diff` revisit and `.gitignore` teach-back, then concept 5 (push/pull)

### Session 10 · 2026-11-30 · 91 min incl. ~10 min break (15:38–17:09) · m05_git_basics
- **Covered:** quiz; `git status --short` codes (`MM`, ` M`, `??`, `A `, `AM`); StatusLines exercise (all three methods)
- **Teach-back:** status codes: after re-explaining 🔁 (first reversed what commit takes; two-column table + email attachment analogy worked) · `??`/`A `/`AM`: after two misses on `AM` 🔁
- **Quiz:** 7/7 correct (m03-005 after one clarifying question; m01-004 and m04-005 borderline, main idea right)
- **Exercise:** in progress, 16/32: StatusLines done; GitCounter, IgnoreRules, PushCheck not started · highest hint level: 1 · review: hasUnstagedChanges used `contains` (false positive on `A  Main.java`, not caught by tests); she fixed it
- **Mood / energy:** steady; short answers; chose to do one more method past the wrap-up offer at 78 min
- **Next:** quiz (13 cards left from 11-30, incl. m03-006, m04-003, m05-001/002/003, plus new m05-004 to 007), then m05 concept 3 (commit, `git log`, `git diff`, messages)
### Session 9 · 2026-11-29 · 69 min incl. ~17 min break (21:18–22:27) · m05_git_basics
- **Covered:** quiz; m05 concept 1 (Terminal: pwd, ls, ls -a, cd, cd ..); concept 2 three places (working folder, staging, history); started `git status --short` codes
- **Teach-back:** Terminal: first try ✅ (was first in the wrong project, GenericsUdemy; noticed via pwd and cd'd to merry-poppins herself) · three places: first try ✅ (recipe-tray check right too) · status codes: not yet ❌ (3 misses on `MM`)
- **Quiz:** 5/7 correct (m04-003 startsWith/contains, m03-006 why-order wrong; m04-002 trim trap right for the first time)
- **Exercise:** not started · highest hint level: 0
- **Mood / energy:** steady and willing; took a 10-min break at 21 min; short answers near the end; chose to wrap up at 68 min
- **Next:** quiz, then re-teach the status codes one at a time (start from `MM`, maybe live in her repo), then StatusLines exercise
### Session 8 · 2026-11-28 · 56 min (17:53–18:49) · m04_strings
- **Covered:** quiz; m04 concept 3 (`equals` vs `==`, `equalsIgnoreCase`, `==` still right for numbers); StatusChecks exercise → m04 complete
- **Teach-back:** `equals` vs `==`: after a nudge 🔁 (predicted `==` gives true; first teach-back "equals compares objects, == compares references", then "we compare the text in the boxes, like what's on the receipt")
- **Quiz:** 5/7 correct (m04-002 trim trap, m03-006 order part wrong)
- **Exercise:** PASS 21/21 · StatusChecks done with no hints · highest hint level: 0 · review: boolean names `statuses` (line 13) and `currency` (line 25) misleading; she chose not to rename
- **Mood / energy:** focused, efficient; short answers; skipped the break and chose to stop at 56 min
- **Next:** quiz (incl. m04-002, m03-006, m04-005), then m05 concept 1
### Session 7 · 2026-11-27 · 86 min (18:56–20:22) · m04_strings
- **Covered:** quiz; revisit "methods give a new String"; rest of concept 2 (`startsWith`, `contains`, `toLowerCase`, capitals trap); TextCleanup.isUkrainianIban and mentionsRefund
- **Teach-back:** methods give a new String: after re-explaining 🔁 (photocopier analogy worked) · startsWith/contains: after a nudge 🔁 (first missed "boolean" and the capitals trap, then named both)
- **Quiz:** 4/7 correct (m03-006, m03-007, m03-003 wrong)
- **Exercise:** in progress, 17/21: TextCleanup done; isUkrainianIban: compile error `startWith` (level 2 point), then passed; mentionsRefund: search-word confusion (level 2), then added `toLowerCase()` on her own · highest hint level: 2 · review: vague box names `a` (line 41) and `number` (line 29), not fixed · StatusChecks not started
- **Mood / energy:** steady and focused; worked straight through without a break; short "check" messages
- **Next:** quiz (incl. m03-006, m03-007, m03-003, new search-word card), then concept 3 (`equals` vs `==`) and StatusChecks
### Session 6 · 2026-11-26 · ~91 min (18:04–19:35; she asked to count from 18:04, clock started 17:51) · m04_strings
- **Covered:** quiz; m04 concept 1 (`String`, `+` glues, left-to-right trap, parentheses), concept 2 part 1 (`trim`, `toUpperCase`, `length`, methods return a new String); Messages exercise, TextCleanup.normalizeCurrency
- **Teach-back:** `+` / parentheses: first try ✅ (predicted "Sum: 2" first, then got "Items: 75" right) · methods return a new String: not yet ❌ in words (3 misses), but correct in her own code and in the follow-up question about `input`
- **Quiz:** 5/7 correct (m03-003 why-part, m03-004 wrong)
- **Exercise:** in progress, 14/21: Messages done (greeting: missing space and `!`, level 1 nudges), normalizeCurrency done with no hints; isUkrainianIban, mentionsRefund, StatusChecks not started · highest hint level: 1 · review: Messages clean, nothing raised
- **Mood / energy:** motivated, skipped the break, chose to continue past the wrap-up offer at ~80 min; short answers near the end
- **Next:** quiz (incl. m04-002, m03-003, m03-004), short revisit of "methods give a new String", then the rest of concept 2 and isUkrainianIban / mentionsRefund
### Session 5 · 2026-11-25 · ~125 min (16:02–18:07, estimate; clock showed 293 from a 14:13 start) · m03_conditions
- **Covered:** quiz; m03 concept 3 (`if / else`), concept 4 (`else if` chains: first match wins, order = priority, range checks can assume earlier ones were false); TransferDecision.decide, FeeTiers.feePercent, TransferDecision.declineReason
- **Teach-back:** if/else: first try ✅ (added "exactly one block") · else-if chains: first try ✅ (added "final else = none of the above") · why blocked card first: after correction 🔁 (first said "wasted time", then got "customer sees the wrong reason")
- **Quiz:** 6/7 correct (m03-001 "don't know", though she answered it in Q1)
- **Exercise:** m03 PASS (26/26, no test files changed) · highest hint level: 2 · decide: returned `"status"` in quotes (level 1) · FeeTiers: compile error String vs int (level 2), review: removed a redundant `>= 10000` and renamed the box from the method name · declineReason: `else (condition)` compile error (level 2), limit vs balance, then reversed sign (level 2); she restructured the nested ifs into a flat chain on her own · review note left for later: line 39 reads opposite to the rule (`limit < amount`)
- **Mood / energy:** motivated and persistent; went straight on instead of a break and chose to finish the module at ~75 min; short "check" messages, no frustration
- **Next:** quiz (incl. m03-001, the new rule→comparison and quotes cards), then m04 concept 1
### Session 4 · 2026-11-24 · ~286 min on the clock incl. a ~2.5 h break (active ~140 min, estimate) · m03_conditions
- **Covered:** finished the git merge + push; `=` revisit (copy, not link); m03 concept 1 (comparisons give a boolean, `=` vs `==`, boundary `<=`), concept 2 (`&&`, `||`, `!`); TransferRules exercise
- **Teach-back:** comparisons / `=` vs `==`: after correction 🔁 (first said "== for strings") · `&&`/`||`: after correction 🔁 · `!`: not yet ❌ (3 misses; later used correctly in code)
- **Quiz:** 6/7 correct (m02-007 `=` direction wrong)
- **Exercise:** in progress: TransferRules done (all its tests green + review bug fixed); TransferDecision and FeeTiers not started, 13/26 failing · highest hint level: 3 (canTransfer) · compile errors: typos (`balaceCents`, `frue`), `cardBlocked = false` in a condition, deleted box still used · review: green but wrong line 37 (limit vs balance) → she fixed it
- **Mood / energy:** motivated and persistent, chose to continue every time; short answers and typos near the end (tired)
- **Next:** quiz (incl. m02-007, m03-001/002), a 2-min `!` flip revisit, then concept 3 (`if / else`) and TransferDecision.decide
### Session 3 · 2026-11-23 · ~140 min on the clock with breaks (active ~80–90 min, estimate) · m02_variables_numbers
- **Covered:** Wallet exercise, concept 3 (`int` maths: `/` drops decimals, `%`, order matters), Fees exercise, concept 4 (`double`, `boolean`, lossy conversion), Cashback exercise
- **Teach-back:** int maths: first try ✅ (added: cut off, not rounded) · types: first try ✅
- **Quiz:** 4/4 correct
- **Exercise:** m02 PASS (16/16, no test files changed) · Wallet: hint level 3 + an extra explanation of the direction of `=`; review asked her to use `balance = balance ...` on all 3 lines, and she did · Fees: no hints (multiplied before dividing on her own); review: brackets around the return value, name `commissionFee` · Cashback: hint level 1 (compile error from a copied line using the other method's names); review: box named the same as its method
- **Mood / energy:** motivated, chose to keep going three times past 40 min; persistent on Wallet, never asked for the answer
- **Next:** quiz (incl. the new `=` direction card m02-007), then a short revisit of re-assignment; m03 lessons once the curriculum file exists
### Session 2 · 2026-11-22 · ~50 min (estimate; the clock reset mid-session) · m01_first_program → m02_variables_numbers
- **Covered:** m01 concept 3 (`;` and comments), m01 concept 4 (reading compiler errors), Receipt exercise, "break it on purpose" step; m02 concept 1 (variables), m02 concept 2 (re-assignment)
- **Teach-back:** `;`/comments: first try ✅ · compiler errors: after correction 🔁 (missed the line number and "fix the first error first") · variables: first try ✅ · re-assignment: after correction 🔁 (said "initial" instead of "current")
- **Quiz:** 2/2 correct
- **Exercise:** m01 PASS (7/7, no test files changed, cleaned up leftover TODOs after review; break-it step done: read file, line and "';' expected" correctly) · highest hint level: 0 · m02 Wallet not started
- **Mood / energy:** focused and quick; wanted to keep going past 40 min
- **Next:** quiz, then the Wallet exercise (re-assignment), then concept 3 (`int` maths, `/` and `%`)
### Session 1 · 2026-11-21 · ~105 min on the clock (app was left open; active time ~30–40 min) · m01_first_program
- **Covered:** concept 1 (`main` runs top to bottom), concept 2 (`println`, exact text, one line each); started the Greeting exercise
- **Teach-back:** main: first try ✅ · println: first try ✅ (also spotted on her own that `"milk "` ≠ `Milk`)
- **Quiz:** no cards due
- **Exercise:** in progress: Greeting tests pass (3/7 passed in total); the 4 Receipt tests fail because Receipt isn't started yet · highest hint level: 0
- **Mood / energy:** focused, confident; a Java/Maven setup problem interrupted the session
- **Next:** quiz (2 cards), then concept 3 (`;` and comments), then the Receipt exercise
