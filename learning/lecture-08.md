# Lecture 8: Functional interfaces, lambdas, Stream API, Optional

Source: https://students.ivanets.ru/lectures/autumn/lecture_08.html
Goal: learn the lecture (skipped earlier; lectures 9-10 already use lambdas).
Deadline: defend homework ../hw-7-streams-polishedblades (MovieEngine, CI 100/100) to the teacher; session 2026-12-19, ~2h.
HW path (code-first): this::m / Type::m / obj::m refs in MovieEngine; Predicate<? super Movie>; laziness (filterMovies/transform, StreamLazinessTest);
Comparator chains in topRated/recommendWith (reversed scope!); stable sorted => ID tie-break in search; Optional chain in similarMovies; OptionalDouble in movieRating;
flatMap+groupingBy+collectingAndThen in genreDecadeStatistics; MovieScorer custom SAM; then lecture extras (reduce vs collect, partitioningBy, orElse vs orElseGet, side effects, anonymous class).
Running example: university model — records Student(id, name, group, status, results), CourseResult(course, grade), enum StudentStatus; scholarship rule (ACTIVE and average >= 4.5).
TS leverage: arrow functions, Array.filter/map/flatMap/reduce/sort. Where it breaks: no function types (target type needed), effectively final capture, streams are lazy and single-use, toList() unmodifiable, Optional instead of null/undefined.

## Path
1. [ ] Behaviour as value: functional interface (SAM), named class vs anonymous class vs lambda; target type (`var r = s -> ...` doesn't compile); `this` in lambda.
2. [ ] Standard interfaces: Predicate/Function/Consumer/Supplier (+ UnaryOperator, BiFunction, IntPredicate, ToIntFunction); choose by signature; Predicate.and.
3. [ ] Comparator: sign of compare; no subtraction (overflow); comparingDouble().reversed().thenComparing().
4. [ ] Capture: effectively final locals.
5. [ ] Method references: 4 forms (static, bound object, unbound/parameter, constructor); String::compareToIgnoreCase as BiFunction.
6. [ ] Stream vs collection; pipeline = source + intermediate + terminal; laziness; single use (IllegalStateException).
7. [ ] filter/map/sorted/distinct/limit; encounter order; toList() unmodifiable vs Collectors.toCollection(ArrayList::new).
8. [ ] Short-circuiting (findFirst, anyMatch), element-by-element flow; sorted needs all; filter before sorted.
9. [ ] flatMap (Stream<List<R>> vs Stream<R>); IntStream, mapToInt, average() -> OptionalDouble.
10. [ ] Terminal ops; reduce (identity, associativity) vs collect; groupingBy + counting, partitioningBy.
11. [ ] Optional: of/ofNullable/empty, map/flatMap/filter, orElse vs orElseGet vs orElseThrow; avoid isPresent+get; return type, not fields.
12. [ ] Side effects: forEach adding to external list is bad; when a plain loop is better; parallelStream caveats.
13. [ ] Mock quiz from the lecture's self-check questions.

## Results
- 2026-12-19 HW-defense session (paused, continue on another machine). HW-path progress:
  - [x] method refs this::m / Type::m / obj::m -> lambdas (form OK; param type needed correction)
  - [x] reading types line by line; map vs flatMap; count() is long
  - [~] groupingBy -> nested groupingBy -> collectingAndThen (explained; check question open)
  - [ ] laziness: filterMovies/transform return before processing (StreamLazinessTest)
  - [ ] search tie-break by ID: sorted is stable + this.movies sorted BY_ID in the constructor
  - [ ] Optional chain in similarMovies: findFirst -> Optional<Movie>, map -> Optional<List<Movie>>, orElse -> List<Movie>
  - [ ] Comparator chains: what reversed() applies to; thenComparing with a lambda comparator vs key extractor
  - [ ] MovieScorer custom @FunctionalInterface; recommend passes a 4-arg lambda
  - [ ] ? super Movie / ? extends R in search/transform
  - [ ] lecture extras: anonymous class -> lambda, Predicate.and/or/negate, effectively final, reduce vs collect, partitioningBy, orElse vs orElseGet, forEach side effects, when a loop is better
