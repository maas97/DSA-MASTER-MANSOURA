import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class CityMap {
    private final HashMap<String, ArrayList<Road>> roads = new HashMap<>();

    public void addRoad(String from, String to, int distance) {
        if (distance < 0) {
            throw new IllegalArgumentException("Road distances cannot be negative.");
        }
        roads.putIfAbsent(from, new ArrayList<>());
        roads.putIfAbsent(to, new ArrayList<>());
        roads.get(from).add(new Road(to, distance));
        roads.get(to).add(new Road(from, distance));
    }

    public void printShortestRoute(String start, String end) {
        if (!roads.containsKey(start) || !roads.containsKey(end)) {
            System.out.println("Unknown city. Check the spelling and capitalization in the file.");
            return;
        }

        HashMap<String, Long> distances = new HashMap<>();
        HashMap<String, String> previous = new HashMap<>();
        PriorityQueue<Road> queue = new PriorityQueue<>(Comparator.comparingLong(road -> road.distance));

        for (String city : roads.keySet()) {
            distances.put(city, Long.MAX_VALUE);
        }
        distances.put(start, 0L);
        queue.add(new Road(start, 0));

        while (!queue.isEmpty()) {
            Road current = queue.remove();
            if (current.distance > distances.get(current.city)) {
                continue;
            }
            if (current.city.equals(end)) {
                break;
            }

            for (Road road : roads.get(current.city)) {
                long total = current.distance + road.distance;
                if (total < distances.get(road.city)) {
                    distances.put(road.city, total);
                    previous.put(road.city, current.city);
                    queue.add(new Road(road.city, total));
                }
            }
        }

        if (distances.get(end) == Long.MAX_VALUE) {
            System.out.println("No route from " + start + " to " + end + ".");
            return;
        }

        LinkedList<String> route = new LinkedList<>();
        String city = end;
        while (city != null) {
            route.addFirst(city);
            city = previous.get(city);
        }
        System.out.println("Shortest route:");
        System.out.println(String.join(" -> ", route));
        System.out.println("Total distance: " + distances.get(end) + " km");
    }
}
