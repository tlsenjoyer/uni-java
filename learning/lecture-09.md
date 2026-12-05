# Lecture 9: Exceptions and I/O

Source: https://students.ivanets.ru/lectures/autumn/lecture_09.html
Goal: pass the 5-question quiz on 2026-12-06. Time budget for prep: ~90 min, extended by 30 min.

## Path (prerequisites first; TS already covers throw/try/catch/finally basics)
1. [ ] Contract: null vs empty vs failure; `poll` vs `remove`; what happens to the lines after a throw (Ex1)
2. [x] Throwable: message, cause, stack trace (recorded at `new`, not at `throw`), suppressed
3. [x] Hierarchy: Throwable > Exception / Error; checked vs unchecked (RuntimeException); new for TS devs
4. [x] catch matching: top-down, subclasses match, specific-before-general or it doesn't compile; multi-catch (Ex2)
5. [x] finally: when it runs; `return` in finally overrides; catching Error
6. [x] `throws`: required for checked exceptions that escape; not part of the signature; interface overrides can't add checked exceptions (Ex3)
7. [x] Wrapping: new exception with cause, reading "Caused by" (Ex4)
8. [x] I/O map: InputStream/OutputStream (bytes) vs Reader/Writer (text), encoding, decorators (Buffered…, InputStreamReader)
9. [x] Files API choice table; try-with-resources, reverse close order, suppressed exceptions
10. [x] Scanner: hasNextInt, the nextInt/nextLine gotcha, no IOException (Ex6)
11. [x] Streams-lite: `Files.lines` is lazy and must be closed; IOException on open, UncheckedIOException while reading (Ex5)
12. [x] Writing: getBytes/OutputStream, Writer, BufferedWriter.flush, Files.writeString truncates; read before write (Ex5)
13. [x] Mock quiz: 5 questions, easy to hard

## Results
- 2026-12-05 mock quiz: Q1 ok (reasoning for AIOOBE was "bad memory access", not RuntimeException ancestry), Q2 half (said exception is "caught by try"; actually discarded by return in finally), Q3 ok, Q4 WRONG (thought impl may add `throws IOException` because throws isn't in the signature), Q5 ok (resources close before catch/finally).
- Review before quiz: override + throws rule; return in finally swallows exceptions.
- Re-check (A no throws / B narrower / C wider): said only B compiles; thinks dropping throws breaks the contract. Correct: A and B compile, C does not. Second re-check (two narrower checked types) correct with right reasoning.
