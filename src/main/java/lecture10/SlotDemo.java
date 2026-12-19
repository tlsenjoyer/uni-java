package lecture10;

import java.util.Objects;

/**
 * Demo (not an exercise): the lecture's SingleSlot with logging.
 * Every log line starts with the name of the thread that executes that line.
 *
 * Run: mise exec -- java src/main/java/lecture10/SlotDemo.java
 */
public class SlotDemo {

  static void log(String what) {
    System.out.println("[" + Thread.currentThread().getName() + "] " + what);
  }

  static final class SingleSlot<T> {
    private T item; // null = slot is empty
    private boolean closed; // true = no more works will come

    synchronized void put(T value) throws InterruptedException {
      Objects.requireNonNull(value);
      log("put(" + value + "): got the monitor");
      while (item != null) {
        log("put: slot is busy, wait()");
        wait();
      }
      item = value;
      log("put: item = " + value + ", notifyAll()");
      notifyAll();
    }

    synchronized T take() throws InterruptedException {
      log("take(): got the monitor");
      while (item == null && !closed) {
        log("take: slot is empty, wait()");
        wait();
        log("take: woke up and got the monitor back, re-checking");
      }
      if (item == null) {
        log("take: empty and closed -> return null");
        return null;
      }
      T value = item;
      item = null;
      log("take: took " + value + ", notifyAll()");
      notifyAll();
      return value;
    }

    synchronized void close() {
      closed = true;
      log("close(): closed = true, notifyAll()");
      notifyAll();
    }
  }

  public static void main(String[] args) throws InterruptedException {
    var incoming = new SingleSlot<String>();

    Runnable task = () -> {
      try {
        while (true) {
          String id = incoming.take();
          if (id == null) {
            log("no more works, run() ends");
            return;
          }
          log("Работа " + id);
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    };

    Thread worker = new Thread(task, "worker-1");
    worker.start(); // from here on, worker-1 runs task.run() on its own

    incoming.put("A");
    incoming.put("B");
    // incoming.close();
    log("join(): waiting for worker-1");
    worker.join();
    log("worker-1 finished, main ends");
  }
}
