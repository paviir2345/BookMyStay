package com.bookmystay;

import java.util.LinkedList;
import java.util.Queue;

public class BookingQueueManager {

    private Queue<String> queue = new LinkedList<>();

    public void addToQueue(String customerName) {
        queue.add(customerName);
        System.out.println(customerName + " added to waiting queue");
    }

    public String getNextCustomer() {
        return queue.poll();
    }

    public boolean hasWaiting() {
        return !queue.isEmpty();
    }
}