public class Main {
    public static void main(String[] args) {
        // Simple 5-city TSP distance matrix
        double[][] dist = {
                {0, 2, 9, 10, 7},
                {2, 0, 6, 4, 3},
                {9, 6, 0, 8, 5},
                {10, 4, 8, 0, 6},
                {7, 3, 5, 6, 0}
        };

        Graph graph = new Graph(dist);

        // Correct constructor call (no named parameters)
        AntColony colony = new AntColony(
                graph,
                20,     // number of ants
                100,    // iterations
                42L     // random seed
        );

        colony.run();

        System.out.println("\nBest tour length: " + colony.bestLength);
        System.out.print("Best tour: ");
        for (int city : colony.bestTour) {
            System.out.print(city + " ");
        }
        System.out.println();
    }
}
