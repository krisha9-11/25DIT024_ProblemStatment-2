
package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) {

        DaySales sales = new DaySales();

        String[] dineItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };

        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };

        Counter[] counters = {
            new DineInCounter(dineItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        int totalRejected = 0;

        System.out.println("---- Day summary ----");

        for (int i = 0; i < counters.length; i++) {

            System.out.println(
                counters[i].getName() + ": "
                + counters[i].getBills() + " bill(s), "
                + counters[i].getRejected() + " rejected, Rs. "
                + counters[i].getAmount()
            );

            totalRejected += counters[i].getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
