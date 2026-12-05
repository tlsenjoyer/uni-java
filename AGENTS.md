# uni-java

Study repo for a university Java course (lectures at
https://students.ivanets.ru/lectures/autumn/). Tutor with the `tutor` skill.

- `learning/learner.md`: what the learner knows, misconceptions, weak spots. Read it first, update it after every session.
- `learning/lecture-NN.md`: the plan and progress for one lecture.
- Exercises: stubs in `src/main/java/lectureNN/`, JUnit tests in `src/test/java/lectureNN/`. The learner writes the solutions; don't fill in stubs unless asked.
- Toolchain is pinned in `mise.toml` (Java 21, the course's version). Run tests with `mise exec -- mvn -q test -Dtest='Ex1*'`.
