package com.thread.supervisor;

import com.thread.sleep.CrystalBall;
import com.thread.sleep.Question;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * SupervisorExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread.supervisor
 * @created Feb 20, 2025
 */
public class SupervisorExample {

    public static void main(String[] args) {
        List<Question> questions = Arrays.asList(
                new Question(Question.Difficulty.EASY, "Am I a good coder?"),
                new Question(Question.Difficulty.MEDIUM, "Will I be able to finish this course?"),
                new Question(Question.Difficulty.EASY, "Will it rain tomorrow?"),
                new Question(Question.Difficulty.EASY, "Will it snow today?"),
                new Question(Question.Difficulty.HARD, "Are you really all-knowing?"),
                new Question(Question.Difficulty.HARD, "Do I have any hidden talents?"),
                new Question(Question.Difficulty.HARD, "Will I live to be greater than 100 years old?"),
                new Question(Question.Difficulty.MEDIUM, "Will I be rich one day?"),
                new Question(Question.Difficulty.MEDIUM, "Should I clean my room?")
        );

        CrystalBall crystalBall = new CrystalBall();
        List<Thread> threads = questions.stream().map(q -> {
            Thread t = new Thread(() -> {
                crystalBall.ask(q);
            });
            return t;
        }).collect(Collectors.toList());

        Thread supervisor = createSupervisor(threads);

        threads.forEach(Thread::start);
        supervisor.start();

    }

    public static Thread createSupervisor(List<Thread> threads) {

        Thread supervisor = new Thread(() -> {
            while (true) {
                List<String> runningThreads = threads.stream().filter(t -> t.isAlive()).map(t -> t.getName()).collect(Collectors.toList());
                System.out.println(Thread.currentThread().getName() + " - Currently running threads: " + runningThreads);
                if (runningThreads.isEmpty()) {
                    break;
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
            System.out.println(Thread.currentThread().getName() + " - All threads completed!");
        });

        // Set the name here...
        supervisor.setName("Supervisor");

        return supervisor;
    };
}

