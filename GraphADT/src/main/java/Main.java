import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Select graph type\n1. Directed\n2. Undirected");
        boolean directed = readInt("Choice: ", 1, 2) == 1;
        System.out.println("Select weight type\n1. Weighted\n2. Unweighted");
        boolean weighted = readInt("Choice: ", 1, 2) == 1;
        Graph graph = new Graph(directed, weighted);

        while (true) {
            System.out.println("\n1. Insert vertex");
            System.out.println("2. Insert edge");
            System.out.println("3. Remove edge");
            System.out.println("4. Print adjacency matrix");
            System.out.println("5. Print adjacency list");
            System.out.println("6. Print vertex degrees");
            System.out.println("0. Exit");
            int choice = readInt("Choice: ", 0, 6);

            if (choice == 0) {
                return;
            }
            if (choice == 1) {
                graph.insertVertex();
                System.out.println("Added vertex " + (graph.size() - 1));
                continue;
            }
            if (graph.size() == 0) {
                System.out.println("Insert a vertex first.");
                continue;
            }

            switch (choice) {
                case 2, 3 -> {
                    int from = readInt("From vertex: ", 0, graph.size() - 1);
                    int to = readInt("To vertex: ", 0, graph.size() - 1);
                    if (choice == 2) {
                        int weight = 1;
                        if (weighted) {
                            weight = readInt("Weight: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
                        }
                        graph.insertEdge(from, to, weight);
                        System.out.println("Edge saved.");
                    } else if (graph.removeEdge(from, to)) {
                        System.out.println("Edge removed.");
                    } else {
                        System.out.println("Edge does not exist.");
                    }
                }
                case 4 -> graph.printMatrix();
                case 5 -> graph.printList();
                case 6 -> graph.printDegrees();
            }
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int number = Integer.parseInt(input.nextLine().trim());
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
                continue;
            }
            System.out.println("Enter a value from " + min + " to " + max + ".");
        }
    }
}
