import java.util.*;

public class QueueDrill {

    public static void main(String[] args) {
        System.out.println("=== 1. BASIC FIFO QUEUE (ArrayDeque) ===");
        // Always use ArrayDeque instead of LinkedList for queues/stacks
        Queue<String> streamQueue = new ArrayDeque<>();
        streamQueue.offer("event_1"); // Safe add (returns false if full)
        streamQueue.offer("event_2");
        streamQueue.offer("event_3");

        System.out.println("Next in line (peek): " + streamQueue.peek()); // event_1
        System.out.println("Processed (poll): " + streamQueue.poll());    // removes event_1
        System.out.println("Remaining: " + streamQueue);

        System.out.println("\n=== 2. SLIDING WINDOW OVER A STREAM (Fixed Size K) ===");
        // Classic DE problem: moving average or rate-limiter over incoming stream
        int[] incomingStream = {10, 20, 30, 40, 50, 60};
        int windowSize = 3;
        Deque<Integer> window = new ArrayDeque<>();
        double runningSum = 0;

        for (int val : incomingStream) {
            window.offerLast(val);
            runningSum += val;

            // Evict oldest element once window exceeds K
            if (window.size() > windowSize) {
                runningSum -= window.pollFirst();
            }

            if (window.size() == windowSize) {
                System.out.printf("Window %s -> Avg: %.1f%n", window, runningSum / windowSize);
            }
        }

        System.out.println("\n=== 3. TIME-BASED STREAMING WINDOW (Rate Limiter Pattern) ===");
        // Keep only events from the last 5 seconds (5000ms)
        long[] timestamps = {1000L, 2000L, 4500L, 6200L, 8000L};
        long windowMs = 5000L;
        Deque<Long> activeEvents = new ArrayDeque<>();

        for (long ts : timestamps) {
            activeEvents.offerLast(ts);
            // Evict expired timestamps from the front
            while (!activeEvents.isEmpty() && ts - activeEvents.peekFirst() > windowMs) {
                activeEvents.pollFirst();
            }
            System.out.println("At t=" + ts + "ms, active events in last 5s: " + activeEvents.size());
        }

        System.out.println("\n=== 4. PRIORITY QUEUE (Top-K / Min-Heap Pattern) ===");
        // Classic DE problem: keep top 2 largest numbers from a stream
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : new int[]{5, 12, 3, 25, 8, 19}) {
            minHeap.offer(num);
            if (minHeap.size() > 2) {
                minHeap.poll(); // Drops the smallest, keeping top 2
            }
        }
        System.out.println("Top 2 in stream: " + minHeap);
    }
}
