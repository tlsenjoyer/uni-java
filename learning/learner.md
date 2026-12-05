# Learner profile

## Environment
- Edits in Neovim with JDT LS (Eclipse compiler); it writes broken classes into target/, so Maven may run stale ECJ output ("Unresolved compilation problem" java.lang.Error). Use `mvn -q clean test`.

## Background
- Knows TypeScript well. Its OOP side (classes, inheritance, interfaces as contracts) only basically.
- Course: SPbU "Технологии программирования", Java 21. Lectures in Russian; tutor in Russian (switched 2026-12-05).

## Self-reported OK-ish (not yet probed)
Lectures 1-7: syntax/Git, classes and encapsulation, abstraction/interfaces/inheritance/polymorphism,
Object/equals/hashCode, String/regex/generics/wrappers/Optional, packages/enum/record, Collections.

## Not covered yet
- Lecture 8 (Streams). Lecture 9 needs only `filter` + `count` and laziness.

## Misconceptions / weak spots
- Thought `finally` and `return` in catch are alternatives ("prints 1 OR F"). Actually: finally runs, then the value is returned. (probe, 2026-12-05)
- Thought assigning to a local in `finally` changes an already-computed `return x;` value (said 2, is 1). Re-checked with a List variant: correct (mutation visible, reassignment not).
- Called NumberFormatException checked (it's under RuntimeException). Unsure how to classify a custom `extends Exception` (RuntimeException being a subclass of Exception confused them). Taught: walk UP the ancestors; RuntimeException/Error among them => unchecked. Re-check 5/5 correct.
- Ex3: wrote `throw WaitlistUnavailableException(...)` without `new` (TS habit? in TS `throw Error()` works). Missed `throws` on the pass-through method; after the compile experiment + async/Promise analogy, solved the `size()` catch-subclass variant correctly.
- Asked about variance (`? super T`) and why overrides may narrow but not widen throws: explained via caller contract; Predicate = boolean test(T).
- Catch-scope wording was imprecise ("try does not rerun"), but says they understood the rule (catch covers only the try block).
- Confused cause and suppressed (said getSuppressed for UncheckedIOException original); re-check correct.
- Thought a failing Files.writeString throws UncheckedIOException (it is checked IOException; Unchecked only from streams). Unsure of outcome: old report is lost (truncated), partial text possible.
- I/O basics OK after one lesson. Picked DataInputStream for a PNG (should be plain InputStream; Data* is for agreed primitive formats).

## Solid (probed)
- Checked exceptions must be declared/caught (got there on second thought: Files.readString without throws doesn't compile).
- Catch order: specific before general, else compile error.

## Session log
- 2026-12-05: started lecture 9 prep. Quiz 2026-12-06: 5 questions, easy to hard.
- 2026-12-05: covered all 13 steps of lecture-09.md; mock 3.5/5. Weak: override may not add checked exceptions; return-in-finally discards exception. Exercises Ex1, Ex2, Ex4-Ex6 not done (only Ex3).
- 2026-12-05 end: override+throws rule fixed after two re-checks. Next session: start with a 2-question warm-up on return-in-finally and override throws, then ask how the quiz went.
- 2026-12-06: before the quiz, did a cheat-sheet review. Then asked about generic wildcards (? extends / ? super, PECS), lecture 5 material; taught with a check question.
