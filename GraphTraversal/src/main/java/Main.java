import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Graph file (Enter for graph.txt): ");
        String path = input.nextLine().trim();

        try (Scanner file = openFile(path)) {
            Graph graph = readGraph(file);
            int start = readStart(input, graph.size());
            printOrder("Recursive DFS", graph.recursiveDFS(start));
            printOrder("Stack DFS", graph.stackDFS(start));
            printOrder("BFS", graph.bfs(start));
            System.out.println("Connected components: " + graph.countComponents());
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Cannot load graph: " + e.getMessage());
        }
    }

    private static Scanner openFile(String path) throws IOException {
        if (!path.isEmpty()) {
            return new Scanner(new File(path));
        }
        InputStream sample = Main.class.getResourceAsStream("/graph.txt");
        if (sample == null) {
            throw new IOException("graph.txt is missing from the resources.");
        }
        return new Scanner(sample);
    }

    private static Graph readGraph(Scanner file) {
        if (!file.hasNextLine()) {
            throw new IllegalArgumentException("The file is empty.");
        }
        int[] header = readPair(file.nextLine());
        int vertices = header[0];
        int edges = header[1];
        if (vertices < 1 || edges < 0) {
            throw new IllegalArgumentException("Use at least one vertex and a nonnegative edge count.");
        }

        Graph graph = new Graph(vertices);
        int count = 0;
        while (file.hasNextLine()) {
            String line = file.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            int[] edge = readPair(line);
            int a = edge[0];
            int b = edge[1];
            if (a < 0 || a >= vertices || b < 0 || b >= vertices) {
                throw new IllegalArgumentException("Invalid vertex in edge " + line);
            }
            graph.addEdge(a, b);
            count++;
        }
        if (count != edges) {
            throw new IllegalArgumentException("Expected " + edges + " edges, found " + count + ".");
        }
        return graph;
    }

    private static int[] readPair(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Expected two integers on this line: " + line);
        }
        return new int[]{Integer.parseInt(parts[0]), Integer.parseInt(parts[1])};
    }

    private static int readStart(Scanner input, int vertices) {
        while (true) {
            System.out.print("Enter starting vertex (0 to " + (vertices - 1) + "): ");
            try {
                int start = Integer.parseInt(input.nextLine().trim());
                if (start >= 0 && start < vertices) {
                    return start;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
                continue;
            }
            System.out.println("That vertex is outside the graph.");
        }
    }

    private static void printOrder(String name, ArrayList<Integer> order) {
        System.out.print(name + ":");
        for (int vertex : order) {
            System.out.print(" " + vertex);
        }
        System.out.println();
    }
}
