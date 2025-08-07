package app;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        System.out.println("Додаємо вершини та ребра:");
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);
        graph.printGraph();

        System.out.println("\nПеревірка наявності:");
        System.out.println("Чи існує вершина 1? " + graph.hasVertex(1));
        System.out.println("Чи існує вершина 4? " + graph.hasVertex(4));
        System.out.println("Чи існує ребро 1-2? " + graph.hasEdge(1, 2));
        System.out.println("Чи існує ребро 1-3? " + graph.hasEdge(1, 3));
        System.out.println("Чи існує ребро 2-4? " + graph.hasEdge(2, 4));

        System.out.println("\nВидаляємо ребро 1-2:");
        graph.removeEdge(1, 2);
        graph.printGraph();

        System.out.println("\nВидаляємо вершину 3:");
        graph.removeVertex(3);
        graph.printGraph();

        System.out.println("\nСусіди вершини 2: " + graph.getNeighbors(2));
    }
}
