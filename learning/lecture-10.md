# Lecture 10: Multithreading and synchronization

Source: https://students.ivanets.ru/lectures/autumn/lecture_10.html
Goal: understand the lecture and pass its quiz (format like lecture 9: ~5 questions, code + "predict/explain"). Deadline not stated yet.
Running example: GradingPair checks student works A and B, saves A.grade/B.grade, prints a summary.

## Path (prerequisites first; TS analogy: event loop is single-threaded, no shared-memory races between callbacks)
1. [x] Program / process / thread: PID, address space, own stack per thread, shared heap; scheduler, context switch. Two `java` runs = two JVMs, share only files.
2. [x] Thread API: Runnable (lambda), `new Thread(task, name)`, run() vs start(), join(), InterruptedException, second start() -> IllegalThreadStateException; nondeterministic output order.
3. [x] Why join and not sleep; join right after start serializes work. Concurrency vs parallelism, 10 vs 7 units, CPU-bound/I/O-bound, latency/throughput, Amdahl (20% serial -> max 5x).
4. [x] Shared mutable state: `completed++` = read/compute/write, interleaving, lost update, race condition, atomic operation.
5. [x] Mutex, critical section; synchronized method (monitor of this), synchronized block, private final guard object; lock released on exception; both read and write must take the same monitor.
6. [x] Consistency of two values: two synchronized calls are not one snapshot; `snapshot()` under one monitor.
7. [x] Semaphore(2): acquire/release, acquire BEFORE try, release in finally; extra permit if acquire inside try and interrupted. Fairness, tryAcquire, P/V.
8. [x] SingleSlot producer/consumer: sleep inside synchronized holds the monitor; busy waiting; wait() releases monitor, notifyAll() keeps it until exit; while not if (other consumer, spurious wakeup); IllegalMonitorStateException; close() + take() returns null.
9. [x] Thread.State: NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED; daemon threads.
10. [x] Deadlock: opposite lock order in current()/afterSave(); fix with global lock order; reentrancy; Coffman's 4 conditions; livelock, starvation, fairness; safety vs liveness.
11. [x] Dining philosophers: why left-then-right deadlocks; homework rule (e.g. one philosopher takes right first / lock forks in global order).
12. [ ] Mock quiz from the lecture's self-check questions, easy to hard.

## Results
- 2026-12-12: steps 1-11 covered in one session. Weak spots: synchronized = lock on a specific object (failed twice, then fixed); methods vs threads (fixed with SlotDemo). Philosophers: proposed "only 2 non-adjacent eat" (needs a waiter handing both forks at once -> breaks hold-and-wait); taught global fork order (breaks circular wait).
- 2026-12-12: also covered ReentrantLock (lock/unlock in finally, tryLock, Condition) and ReentrantLock vs Semaphore; asked about sealed/permits. Quiz on lecture 10 the same day; gave a last-minute cheat sheet, mock quiz not done. Next: ask how the quiz went.
