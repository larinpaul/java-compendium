import java.util.*;
import java.util.stream.Collectors;

public class MapDrill {

    public static void main(String[] args) {
        System.out.println("=== 1. BASICS & SAFE LOOKUPS ===");
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 90);
        scores.putIfAbsent("Alice", 50); // Won't overwrite 90
        scores.putIfAbsent("Bob", 75);

        System.out.println("Alice: " + scores.get("Alice"));
        System.out.println("Charlie (default): " + scores.getOrDefault("Charlie", 0));
        System.out.println("Has Bob? " + scores.containsKey("Bob"));

        System.out.println("\n=== 2. FREQUENCY COUNTING (Classic DE Pattern) ===");
        List<String> events = List.of("CLICK", "VIEW", "CLICK", "PURCHASE", "VIEW", "CLICK");
        Map<String, Integer> counts = new HashMap<>();
        for (String e : events) {
            counts.merge(e, 1, Integer::sum); // Cleanest way to count
        }
        System.out.println("Event counts: " + counts);

        System.out.println("\n=== 3. GROUPING INTO LISTS (computeIfAbsent) ===");
        List<String[]> logs = List.of(
            new String[]{"user1", "login"},
            new String[]{"user2", "login"},
            new String[]{"user1", "logout"}
        );
        Map<String, List<String>> userActions = new HashMap<>();
        for (String[] log : logs) {
            userActions.computeIfAbsent(log[0], k -> new ArrayList<>()).add(log[1]);
        }
        System.out.println("User actions: " + userActions);

        System.out.println("\n=== 4. ITERATING & SORTING BY VALUE (Top-N Pattern) ===");
        counts.forEach((k, v) -> System.out.println(k + " -> " + v));

        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(counts.entrySet());
        sorted.sort(Map.Entry.<String, Integer>comparingByValue().reversed());
        System.out.println("Top event: " + sorted.get(0).getKey() + " (" + sorted.get(0).getValue() + ")");

        System.out.println("\n=== 5. STREAM TO MAP (With Duplicate Key Safety) ===");
        Map<String, Long> streamCounts = events.stream()
            .collect(Collectors.groupingBy(e -> e, Collectors.counting()));
        System.out.println("Stream counts: " + streamCounts);
    }
}
