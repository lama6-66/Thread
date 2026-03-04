
public class Deadlock {
    static class Friend {
        private final String name;

        public Friend(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }

        // each thread grabs one object and waits for the other.
        // Since neither releases what it holds, they’re stuck forever (classic
        // deadlock).
        public synchronized void bow(Friend bower) {
            System.out.format("%s: %s"
                    + " has bowed to me!%n",
                    this.name, bower.getName());
            bower.bowBack(this);
        }

        public synchronized void bowBack(Friend bower) {
            System.out.format("%s: %s"
                    + " has bowed back to me!%n",
                    this.name, bower.getName());
        }
    }

    public static void main(String[] args) {
        final Friend alphonse = new Friend("Alphonse");
        final Friend gaston = new Friend("Gaston");
        new Thread(new Runnable() {
            public void run() {
                alphonse.bow(alphonse);
            }
        }).start();
        new Thread(new Runnable() {
            public void run() {
                gaston.bow(gaston);
            }
        }).start();
    }
}

/**
 * Copyright and License: The Java SE Tutorial
 * Copyright 1995, 2014, Oracle Corporation and/or its affiliates (Oracle). All
 * rights reserved.
 */