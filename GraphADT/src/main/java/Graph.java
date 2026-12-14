import java.util.StringJoiner;

public class Graph {
    private Integer[][] matrix = new Integer[0][0];
    private final boolean directed;
    private final boolean weighted;

    public Graph(boolean directed, boolean weighted) {
        this.directed = directed;
        this.weighted = weighted;
    }

    public int size() {
        return matrix.length;
    }

    public void insertVertex() {
        int n = size();
        Integer[][] larger = new Integer[n + 1][n + 1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                larger[i][j] = matrix[i][j];
            }
        }
        matrix = larger;
    }

    public void insertEdge(int from, int to, int weight) {
        matrix[from][to] = weighted ? weight : 1;
        if (!directed) {
            matrix[to][from] = matrix[from][to];
        }
    }

    public boolean removeEdge(int from, int to) {
        if (matrix[from][to] == null) {
            return false;
        }
        matrix[from][to] = null;
        if (!directed) {
            matrix[to][from] = null;
        }
        return true;
    }

    public void printMatrix() {
        int width = Math.max(4, String.valueOf(size()).length() + 1);
        for (Integer[] row : matrix) {
            for (Integer value : row) {
                if (value != null) {
                    width = Math.max(width, value.toString().length() + 1);
                }
            }
        }

        String cell = "%" + width + "s";
        String missing = weighted ? "-" : "0";
        System.out.println("\nAdjacency Matrix");
        System.out.printf(cell, "");
        for (int j = 0; j < size(); j++) {
            System.out.printf(cell, j);
        }
        System.out.println();

        for (int i = 0; i < size(); i++) {
            System.out.printf(cell, i);
            for (int j = 0; j < size(); j++) {
                Integer value = matrix[i][j];
                System.out.printf(cell, value == null ? missing : value);
            }
            System.out.println();
        }
    }

    public void printList() {
        System.out.println("\nAdjacency List");
        System.out.printf("%-10s%s%n", "Vertex", "Neighbors");
        for (int i = 0; i < size(); i++) {
            StringJoiner neighbors = new StringJoiner(", ");
            for (int j = 0; j < size(); j++) {
                if (matrix[i][j] != null) {
                    String entry = String.valueOf(j);
                    if (weighted) {
                        entry += " (" + matrix[i][j] + ")";
                    }
                    neighbors.add(entry);
                }
            }
            System.out.printf("%-10d%s%n", i, neighbors.setEmptyValue("-"));
        }
    }

    public void printDegrees() {
        if (directed) {
            System.out.printf("%n%-10s%-12s%s%n", "Vertex", "In-degree", "Out-degree");
        } else {
            System.out.printf("%n%-10s%s%n", "Vertex", "Degree");
        }

        for (int i = 0; i < size(); i++) {
            int incoming = 0;
            int outgoing = 0;
            for (int j = 0; j < size(); j++) {
                if (matrix[j][i] != null) {
                    incoming++;
                }
                if (matrix[i][j] != null) {
                    outgoing++;
                }
            }
            if (directed) {
                System.out.printf("%-10d%-12d%d%n", i, incoming, outgoing);
            } else {
                int degree = outgoing;
                if (matrix[i][i] != null) {
                    degree++;
                }
                System.out.printf("%-10d%d%n", i, degree);
            }
        }
    }
}
