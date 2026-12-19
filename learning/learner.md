# Learner profile

## Environment
- Edits in Neovim with JDT LS (Eclipse compiler); it writes broken classes into target/, so Maven may run stale ECJ output ("Unresolved compilation problem" java.lang.Error). Use `mvn -q clean test`.

## Background
- Knows TypeScript well. Its OOP side (classes, inheritance, interfaces as contracts) only basically.
- Course: SPbU "Технологии программирования", Java 21. Lectures in Russian; tutor in Russian (switched 2026-12-05).

## Self-reported OK-ish (not yet probed)
Lectures 1-7: syntax/Git, classes and encapsulation, abstraction/interfaces/inheritance/polymorphism,
Object/equals/hashCode, String/regex/generics/wrappers/Optional, packages/enum/record, Collections.

## Lecture 8 (started 2026-12-12, learning/lecture-08.md)
- Probe 0/4: thinks `var f = (Integer x) -> ...` compiles (TS habit: lambdas have a type of their own; Java needs a target type);
  thinks a lambda can do `count++` on a captured local (TS closures; Java needs effectively final);
  expects intermediate ops to run without a terminal op (eager like Array.map); doesn't know map vs flatMap.

- HW7 defense probe 2026-12-19 (code-first, ~0.5/4): wrote `this::hasReviews` as `() -> this.hasReviews()` (lost the Movie param; doesn't map ref to SAM signature);
  wants `filter(this.hasReviews)` like TS (methods aren't values in Java); thought ID tie-break in search comes from test's comparator (not: stable sorted + id-sorted source);
  still thinks intermediate ops run eagerly (said all `check` lines print); thinks findFirst/Optional.map give Stream<Movie> and orElse acts on an empty stream (Optional unknown).
- 2026-12-19 session: lambda FORM from a method ref now right, but names the lambda param type wrongly (said Movie for ScoredMovie::movie and for a Stream<Genre>;
  picked Object from contains(Object)). Taught: param type = element type of the stream at that line; annotate types line by line. Confused "result" of a lambda
  with "function" until shown the TS arr.map analogy (param / return / resulting stream type). Didn't know flatMap; after TS Array.flatMap analogy
  correctly traced GenreMovie flatMap (Stream<GenreMovie>, 2 elements per 2-genre movie). Said count() returns Integer (it's long). Finds Collectors confusing.

## Lecture 10 context
- Heard lecture 10 in class (teacher skipped code details); has NOT read the page. Show the lecture's code (GradingPair, Progress, SingleSlot...) before referring to it.
- Role names from the lecture (приёмщик, регистратор) confuse them: call threads by name — main (put), worker-1/worker-2 (take).
- KEY MISCONCEPTION (L10): thinks methods have their own thread/state ("main BLOCKED, put TIMED_WAITING"; "put calls notifyAll, not main"). A method is executed by the thread that calls it; states belong to threads. Same root as run() vs start(). Re-check. Resolved 2026-12-12 with SlotDemo log (src/main/java/lecture10/SlotDemo.java); one miss on "who runs take() in a lambda" they attribute to question wording. Prefers short, unambiguous questions; low on time.

## Misconceptions / weak spots
- Thought `finally` and `return` in catch are alternatives ("prints 1 OR F"). Actually: finally runs, then the value is returned. (probe, 2026-12-05)
- Thought assigning to a local in `finally` changes an already-computed `return x;` value (said 2, is 1). Re-checked with a List variant: correct (mutation visible, reassignment not).
- Called NumberFormatException checked (it's under RuntimeException). Unsure how to classify a custom `extends Exception` (RuntimeException being a subclass of Exception confused them). Taught: walk UP the ancestors; RuntimeException/Error among them => unchecked. Re-check 5/5 correct.
- Ex3: wrote `throw WaitlistUnavailableException(...)` without `new` (TS habit? in TS `throw Error()` works). Missed `throws` on the pass-through method; after the compile experiment + async/Promise analogy, solved the `size()` catch-subclass variant correctly.
- Asked about variance (`? super T`) and why overrides may narrow but not widen throws: explained via caller contract; Predicate = boolean test(T).
- Catch-scope wording was imprecise ("try does not rerun"), but says they understood the rule (catch covers only the try block).
- Confused cause and suppressed (said getSuppressed for UncheckedIOException original); re-check correct.
- Thought a failing Files.writeString throws UncheckedIOException (it is checked IOException; Unchecked only from streams). Unsure of outcome: old report is lost (truncated), partial text possible.
- Real quiz 2026-12-06: ignored parseInt's return value (printed input, "003" should print 3); said caller gets the read IOException, missed that catch wraps it: outer.getCause() is the read failure, its getSuppressed() holds the close failure.
- L10 probe: forgot `worker.run()` runs the task in the CURRENT thread (missed "run -> main"). Race on completed++: right answer (1 or 2) but blamed postfix copy semantics; real cause is read-modify-write in 3 steps (++x races the same). Didn't parse `java ... &` (two processes).
- L10: thought `Thread.sleep(10)` before completed++ "probably fixes" the race (timing hack). Teach: sleep changes probabilities, not atomicity. Re-check later.
- L10: thought `synchronized (new Object())` inside the method fixes the race: believes synchronized protects the CODE, not that threads must contend for the SAME lock object. Also asked: mutex vs monitor, Java `this` vs JS, why a private guard object.
  Re-check failed too: thought a synchronized method on two DIFFERENT instances (p1, p2) updating a static field is safe ("synchronized = shared lock"). Core gap: which object is `this` = which monitor.
  Then fixed: lock table (same instance waits, different instances do not, static LOCK shared) correct. Misread p1/p2 in one item: tip = write out `this` per call.
- I/O basics OK after one lesson. Picked DataInputStream for a PNG (should be plain InputStream; Data* is for agreed primitive formats).

## Solid (probed)
- Review 2026-12-12: return in finally swallows exception (returns value); override can't add checked throws but may add unchecked; RuntimeException subclass => unchecked. All correct.
- Checked exceptions must be declared/caught (got there on second thought: Files.readString without throws doesn't compile).
- Catch order: specific before general, else compile error.

## Session log
- 2026-12-05: started lecture 9 prep. Quiz 2026-12-06: 5 questions, easy to hard.
- 2026-12-05: covered all 13 steps of lecture-09.md; mock 3.5/5. Weak: override may not add checked exceptions; return-in-finally discards exception. Exercises Ex1, Ex2, Ex4-Ex6 not done (only Ex3).
- 2026-12-05 end: override+throws rule fixed after two re-checks. Next session: start with a 2-question warm-up on return-in-finally and override throws, then ask how the quiz went.
- 2026-12-06: before the quiz, did a cheat-sheet review. Then asked about generic wildcards (? extends / ? super, PECS), lecture 5 material; taught with a check question.
- 2026-12-12: real lecture-9 quiz result: 3/5 full, 2 partial (see misconceptions). Review warm-up 3/3. Then starting lecture 10 (multithreading), learning/lecture-10.md.
- 2026-12-12: lecture 10 steps 1-11 + ReentrantLock in one session; quiz the same day. L10 quiz result: 99/100.
- 2026-12-12: started lecture 8 (deadline not given yet). Probe 0/4, see Lecture 8 section.
- 2026-12-19: HW7 (MovieEngine) defense prep, ~2h budget, code-first. Done: method refs (3 kinds), lambda param types, map vs flatMap, groupingBy layers.
  Paused to switch machines at an open check question: type of ratingDistributionByGenre with only groupingBy(GenreMovie::genre) (answer Map<Genre, List<GenreMovie>>).
  Next: that question, then laziness (probe Q3), stable sorted / ID tie-break (probe Q2), Optional chain in similarMovies (probe Q4), Comparator.reversed scope, MovieScorer, ? super.
