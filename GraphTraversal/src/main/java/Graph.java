import java.util.ArrayDeque;
import java.util.ArrayList;

public class Graph {
    private final ArrayList<ArrayList<Integer>> neighbors = new ArrayList<>();

    public Graph(int vertices) {
        for (int i = 0; i < vertices; i++) {
            neighbors.add(new ArrayList<>());
        }
    }

    public int size() {
        return neighbors.size();
    }

    public void addEdge(int a, int b) {
        neighbors.get(a).add(b);
        neighbors.get(b).add(a);
    }

    public ArrayList<Integer> recursiveDFS(int start) {
        boolean[] visited = new boolean[size()];
        ArrayList<Integer> order = new ArrayList<>();
        visit(start, visited, order);
        return order;
    }

    private void visit(int vertex, boolean[] visited, ArrayList<Integer> order) {
        visited[vertex] = true;
        order.add(vertex);
        for (int next : neighbors.get(vertex)) {
            if (!visited[next]) {
                visit(next, visited, order);
            }
        }
    }

    public ArrayList<Integer> stackDFS(int start) {
        boolean[] visited = new boolean[size()];
        ArrayList<Integer> order = new ArrayList<>();
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int vertex = stack.pop();
            if (visited[vertex]) {
                continue;
            }
            visited[vertex] = true;
            order.add(vertex);

            ArrayList<Integer> list = neighbors.get(vertex);
            for (int i = list.size() - 1; i >= 0; i--) {
                int next = list.get(i);
                if (!visited[next]) {
                    stack.push(next);
                }
            }
        }
        return order;
    }

    public ArrayList<Integer> bfs(int start) {
        return bfs(start, new boolean[size()]);
    }

    private ArrayList<Integer> bfs(int start, boolean[] visited) {
        ArrayList<Integer> order = new ArrayList<>();
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            order.add(vertex);
            for (int next : neighbors.get(vertex)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }
        return order;
    }

    public int countComponents() {
        boolean[] visited = new boolean[size()];
        int count = 0;
        for (int i = 0; i < size(); i++) {
            if (!visited[i]) {
                bfs(i, visited);
                count++;
            }
        }
        return count;
    }
}
