import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Road file (Enter for roads.txt): ");
        String path = input.nextLine().trim();

        try (Scanner file = openFile(path)) {
            CityMap map = readMap(file);
            System.out.print("Starting city: ");
            String start = input.nextLine().trim();
            System.out.print("Destination city: ");
            String end = input.nextLine().trim();
            map.printShortestRoute(start, end);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Cannot load map: " + e.getMessage());
        }
    }

    private static Scanner openFile(String path) throws IOException {
        if (!path.isEmpty()) {
            return new Scanner(new File(path));
        }
        InputStream sample = Main.class.getResourceAsStream("/roads.txt");
        if (sample == null) {
            throw new IOException("roads.txt is missing from the resources.");
        }
        return new Scanner(sample);
    }

    private static CityMap readMap(Scanner file) {
        CityMap map = new CityMap();
        int count = 0;
        while (file.hasNextLine()) {
            String line = file.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+");
            if (parts.length != 3) {
                throw new IllegalArgumentException("Expected two cities and a distance: " + line);
            }
            int distance = Integer.parseInt(parts[2]);
            map.addRoad(parts[0], parts[1], distance);
            count++;
        }
        if (count == 0) {
            throw new IllegalArgumentException("The file contains no roads.");
        }
        return map;
    }
}
