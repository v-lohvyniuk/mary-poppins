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
| `pictures/m02_assignment_direction.svg` | `=`: the right side is worked out first, then goes INTO the box on the left | any `=` direction slip, quiz cards m02-002 / m02-007 / m03-001 / m03-003, "update the same box" |
| `pictures/m05_git_three_places.html` | **interactive**: working folder → staging area → history, with the live `git status --short` code | m05 concept 2, and her open struggle reading `MM`, `AM`, ` M`, `M ` |
| `pictures/m06_method_header.svg` | the parts of a header: magic word, what comes out, name, what goes in, plus `return` | m06 concept 1, a header mistake ("has no method …"), m03-004 (returning a fixed value) |
| `pictures/m07_array_indexes.svg` | an array numbered from 0, `length`, last = `length - 1`, index out of bounds | m07 concept 1, any "Index N out of bounds" |
| `pictures/m07_loop_tracer.html` | **interactive**: a classic `for` loop round by round, with `i = 1` and `<=` bug switches | m07 concept 2, off-by-one, running totals; m08 concept 1 (trace a `while` the same way) |
| `pictures/m08_scope_boxes.svg` | scope: a box created in the method lives to the `return`; a box created inside the loop is fresh each round and gone after it | m08 concept 2, any "cannot find symbol" at a `return` after a loop, a counter that resets every round |

The curriculum file can also have a **Picture** line under a concept. Follow it: it says which file to use or what to draw.

## 2. Show it
1. Once per session, before the first picture: call `mcp__visualize__read_me` (modules `diagram` for an SVG, `interactive` for an HTML file). Don't mention this call to her.
2. Write **one short line** first that says what she'll see. Then call `mcp__visualize__show_widget` with:
   - `widget_code`: the file's content, **exactly as it is**. Don't change ready-made pictures. Read the file with the Read tool first.
   - `title`: the file name without the extension.
   - `loading_messages`: one short, friendly line.
3. Interactive picture: tell her **what to click** in one line (e.g. "Press *Start: saved file*, then Edit, git add, Edit. What code do you see?").
4. Then **ask one question about the picture** ("Which box changes?", "What's in `total` after round 2?"). Her answer counts as a check, not as the teach-back: the teach-back is still in her own words, afterwards.

## 3. No ready-made picture: draw one
Only when it really helps (structure, flow, state). Rules:
- **Different domain than the exercise** (same as code examples), and never anything that shows how to solve her exercise.
- One idea, at most 5 boxes, short labels (≤ 5 words), English labels (keep Java names as they are), even when you teach in Ukrainian. The explanation goes in your message, not inside the picture.
- Follow the design rules that `read_me` gives you (light and dark mode, sizes).
- No clickable answers that send text for her (`sendPrompt`) in quiz or teach-back pictures: she must answer in her own words.
- If the drawing turns out wrong or confusing, don't patch it. Say so and use a text diagram instead.
- A new picture that worked well (she got the concept right after it): mention it at /wrap-up under **For reviewer**, so the lead can make it a ready-made one.

## 4. If the picture tools are not available
If `mcp__visualize__show_widget` isn't available or fails: draw a small **text diagram** instead (≤ 12 lines, in a code block, boxes with `┌─┐` and arrows `→ ▲`). Same rules: one idea, then a question. Add one line under **For reviewer** at /wrap-up: "picture tool not available".
