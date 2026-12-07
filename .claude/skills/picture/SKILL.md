---
name: picture
description: Show the learner a small picture or interactive diagram inline in the chat to explain one concept. Use when a concept has structure, flow or changing state (boxes, places, steps, rounds), when a teach-back failed and you need to explain differently, when a quiz card shows an old gap, or when she asks to see it drawn.
argument-hint: "[concept or picture file]"
allowed-tools: Read Glob mcp__visualize__read_me mcp__visualize__show_widget
---

# Picture: show one idea, then ask about it

A picture is part of teaching, not decoration. **One picture = one idea.** It never replaces the teach-back.

## 1. Is there a ready-made picture?
Check the table below (and `pictures/` next to this file). A ready-made picture is tested: prefer it over drawing a new one.

| File | Concept | Use when |
|---|---|---|
| `pictures/m02_assignment_direction.html` | **interactive**: four versions of one line in a points method (`points = points + 50;`, `int points = points + 50;`, `bonus = points + 50;`, `points + 50 = points;`). She guesses the value of `points` or "won't compile"; then she sees the boxes before and after, or the real compile message | any `=` direction slip, a new box instead of updating the same box (`int count = count + 2`), quiz cards m02-002 / m02-007 / m03-001 / m03-003 / m05-013 |
| `pictures/m05_git_three_places.html` | **interactive**: editor → table → tray → history, plus GitHub outside the laptop. After each action (edit, save, git add, commit, push) she guesses the `git status --short` code before it shows; a challenge asks her to build a given code | m05 concept 2, reading `MM`, `AM`, ` M`, `M `, editor save vs `git add`, laptop vs GitHub (cards m05-002 / 003 / 004) |
| `pictures/m06_header_mismatch.html` | **interactive**: four real messages (inputs don't match, no method with that name, `expected: <600> but was: <200>` from a fixed `return`, a boolean returned from an `int` method). She clicks the part of the method each message is about | m06 concept 1 (the m06 curriculum still names the old `m06_method_header.svg` and says "name the four parts": first ask her to name the parts of case 1's header in her own words, then play the cases), any "has no method …" or "inputs don't match", m03-004 (returning a fixed value) |
| `pictures/m07_array_indexes.svg` | an array numbered from 0, `length`, last = `length - 1`, index out of bounds | m07 concept 1, any "Index N out of bounds" |
| `pictures/m07_loop_tracer.html` | **interactive**: a `for` loop prints a playlist, with `i = 1` and `<=` switches. Before each round she guesses: prints a line, loop stops, or crash; then the real console line or exception shows | m07 concept 2 (the `<=` switch only after the countRefunds bug hunt, because it shows that bug), off-by-one, "Index N out of bounds"; m08 concept 1 (then trace a `while` the same way in text) |
| `pictures/m08_scope_boxes.html` | **interactive**: she puts `System.out.println(total);` or `System.out.println(size);` at one of three places (before, inside, after the loop) and guesses whether it compiles; then the real `cannot find symbol` from check.sh or the console output | m08 concept 2, any "cannot find symbol" after a loop, a counter created inside the loop |

**Old names:** a curriculum that names `m02_assignment_direction.svg`, `m08_scope_boxes.svg` or `m06_method_header.svg` means the `.html` picture in the table (for m06: `m06_header_mismatch.html`).

The curriculum file can also have a **Picture** line under a concept. Follow it: it says which file to use or what to draw.

## 2. Show it
1. Once per session, before the first picture: call `mcp__visualize__read_me` (modules `diagram` for an SVG, `interactive` for an HTML file). Don't mention this call to her.
2. Write **one short line** first that says what she'll see. Then call `mcp__visualize__show_widget` with:
   - `widget_code`: the file's content, **exactly as it is**. Don't change ready-made pictures. Read the file with the Read tool first.
   - `title`: the file name without the extension.
   - `loading_messages`: one short, friendly line.
3. Interactive picture: tell her **what to click** in one line (e.g. "Press *Start: committed file*, then edit, save, git add. Guess each code before it shows.").
   - The ready-made pictures ask her to **guess before they show the answer**. Let her guess herself. Don't say the answer, and don't explain what the *Why?* button would say before she has answered.
4. Then **ask one question about the picture** ("Which box changes?", "What's in `total` after round 2?"). Her answer counts as a check, not as the teach-back: the teach-back is still in her own words, afterwards.

## 3. No ready-made picture: draw one
Only when it really helps (structure, flow, state). Rules:
- **Different domain than the exercise** (same as code examples), and never anything that shows how to solve her exercise.
- These limits are for pictures you draw on the spot (ready-made ones are built and tested by the course designer): one idea, at most 5 boxes, short labels (≤ 5 words), English labels (keep Java names as they are), even when you teach in Ukrainian. The explanation goes in your message, not inside the picture.
- Follow the design rules that `read_me` gives you (light and dark mode, sizes).
- No clickable answers that send text for her (`sendPrompt`) in quiz or teach-back pictures: she must answer in her own words.
- If the drawing turns out wrong or confusing, don't patch it. Say so and use a text diagram instead.
- A new picture that worked well (she got the concept right after it): mention it at /wrap-up under **For reviewer**, so the lead can make it a ready-made one.

## 4. If the picture tools are not available
If `mcp__visualize__show_widget` isn't available or fails: draw a small **text diagram** instead (≤ 12 lines, in a code block, boxes with `┌─┐` and arrows `→ ▲`). Same rules: one idea, then a question. Add one line under **For reviewer** at /wrap-up: "picture tool not available".
