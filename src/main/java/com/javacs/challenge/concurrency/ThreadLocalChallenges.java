package com.javacs.challenge.concurrency;

import com.sun.jdi.event.ThreadDeathEvent;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;

public final class ThreadLocalChallenges {
    private void threadIsolation() {
        ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 100);

        Thread thread_1 = new Thread(() -> {
            threadLocal.set(200);
            System.out.println(threadLocal.get());
        });
        thread_1.setName("first");

        Thread thread_2 = new Thread(() -> {
            threadLocal.set(300);
            System.out.println(threadLocal.get());
        });
        thread_2.setName("second");

        thread_1.start();
        thread_2.start();


        try {
            thread_1.join();
            thread_2.join();
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("[ERORR] " + Thread.currentThread().getName());

            throw new RuntimeException(e);
        }
    }

    private void threadReuses() {
        ThreadLocal<String> stringThreadLocal = new ThreadLocal<>();

        try (ExecutorService executorService = Executors.newSingleThreadExecutor()) {
            executorService.execute(() -> {
                stringThreadLocal.set("Arsam");
            });

            executorService.execute(() ->
                    System.out.println(stringThreadLocal.get())
            );

            executorService.execute(stringThreadLocal::remove);

            executorService.execute(() ->
                    System.out.println(stringThreadLocal.get())
            );
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

     private void threadInitialValue() {
        ThreadLocal<ArrayList<Integer>> threadLocal = ThreadLocal.withInitial(ArrayList::new);

        Thread thread_1 = new Thread(() -> {
            ArrayList<Integer> list = threadLocal.get();
            list.add(1);
            list.add(2);
            list.add(3);
            threadLocal.set(list);
            threadLocal.get().forEach(System.out::println);
        });

         Thread thread_2 = new Thread(() -> {
             ArrayList<Integer> list = new ArrayList<>();
             list.add(4);
             list.add(5);
             threadLocal.set(list);
             threadLocal.get().forEach(System.out::println);
         });

         thread_1.start();
         thread_2.start();


         try {
             thread_1.join();
             thread_2.join();
         }
         catch (InterruptedException e) {
             Thread.currentThread().interrupt();
             System.err.println("[ERORR] " + Thread.currentThread().getName());

             throw new RuntimeException(e);
         }
     }

     public final class ThreadSafety {
         ThreadLocal<ArrayList<Integer>> threadLocal;
        ThreadSafety(Supplier<ArrayList<Integer>> arrayList) {
            threadLocal = ThreadLocal.withInitial(arrayList);
        }

        public synchronized void operation() {
            Thread thread1 = new Thread(() -> {
                ArrayList<Integer> list = threadLocal.get();
                list.add(1);
                list.add(2);
                threadLocal.set(list);
            });

            Thread thread2 = new Thread(() -> {
                ArrayList<Integer> list = threadLocal.get();
                list.add(3);
                list.add(4);
                threadLocal.set(list);
            });

            thread1.start();
            thread2.start();

            try  {
                thread1.join();
                thread2.join();
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }
     }

     // for testing
    public static void main(String[] args) {
        new ThreadLocalChallenges().threadInitialValue();
    }
}
