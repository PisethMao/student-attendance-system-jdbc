package co.istad.jdbc.util;

import java.util.concurrent.atomic.AtomicBoolean;

public class ConsoleFx {
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CLEAR = "\u001B[2J";
    public static final String HOME = "\u001B[H";

    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.fillInStackTrace();
        }
    }

    public static void clearScreen() {
        System.out.print(CLEAR + HOME);
        System.out.flush();
    }

    public static void progressBar(String label, int steps, long total) {
        long perStep = Math.max(1, total / steps);
        int width = 28;
        for (int i = 0; i <= steps; i++) {
            int filled = (int) ((i / (double) steps) * width);
            int percent = (int) ((i / (double) steps) * 100);
            String bar = "█".repeat(filled) + "░".repeat(width - filled);
            System.out.println("\r" + CYAN + label + RESET + "[" + bar + "]" + percent + "%");
            System.out.flush();
            sleep(perStep);
        }
        System.out.println();
    }

    public static Spinner spinner(String message) {
        Spinner spinner = new Spinner(message);
        spinner.start();
        return spinner;
    }

    public static void pulseTitle(String title, int loops) {
        for (int i = 0; i < loops; i++) {
            clearScreen();
            System.out.println(BOLD + CYAN + "=== " + title + " ===" + RESET);
            System.out.println(GREEN + "Loading modules..." + RESET);
            sleep(1000);
            clearScreen();
            System.out.println(BOLD + CYAN + "== " + title + " ==" + RESET);
            System.out.println(GREEN + "Loading modules..." + RESET);
            sleep(1000);
        }
    }

    public static class Spinner {
        private final AtomicBoolean running = new AtomicBoolean(true);
        private final String message;

        Spinner(String message) {
            this.message = message;
        }

        public void start() {
            Thread spinnerThread = new Thread(() -> {
                char[] frames = {'|', '/', '-', '\\'};
                int i = 0;
                while (running.get()) {
                    System.out.print("\r" + YELLOW + frames[i++ % frames.length] + RESET + " " + message);
                    System.out.flush();
                    sleep(90);
                }
            });
            spinnerThread.setDaemon(true);
            spinnerThread.start();
        }

        public void stop(String f) {
            running.set(false);
            sleep(100);
            System.out.print("\r" + GREEN + "✅ Done!" + RESET + " " + f + " ");
            System.out.flush();
        }
    }
}
