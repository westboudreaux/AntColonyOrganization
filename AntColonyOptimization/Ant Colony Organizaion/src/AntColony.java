import java.util.Random;

public class AntColony {
    private final Graph graph;
    private final int numAnts;
    private final int iterations;

    private final double alpha = 1.0;     // pheromone importance
    private final double beta = 5.0;      // heuristic importance
    private final double rho = 0.5;       // pheromone evaporation
    private final double Q = 100.0;       // pheromone deposit constant

    private final double[][] pheromone;
    private final Random rand;

    public int[] bestTour;
    public double bestLength = Double.MAX_VALUE;

    public AntColony(Graph graph, int numAnts, int iterations, long seed) {
        this.graph = graph;
        this.numAnts = numAnts;
        this.iterations = iterations;
        this.rand = new Random(seed);

        this.pheromone = new double[graph.n][graph.n];
        for (int i = 0; i < graph.n; i++)
            for (int j = 0; j < graph.n; j++)
                pheromone[i][j] = 1.0;  // baseline initial pheromone
    }

    public void run() {
        for (int iter = 0; iter < iterations; iter++) {
            Ant[] ants = new Ant[numAnts];

            // Step 1: each ant constructs a tour
            for (int k = 0; k < numAnts; k++) {
                ants[k] = new Ant(graph, pheromone, alpha, beta, rand);
                ants[k].constructTour();

                if (ants[k].tourLength < bestLength) {
                    bestLength = ants[k].tourLength;
                    bestTour = ants[k].tour.clone();
                }
            }

            // Step 2: global pheromone update
            evaporatePheromone();
            depositPheromone(ants);

            System.out.printf("Iteration %d | Best length = %.3f\n", iter, bestLength);
        }
    }

    private void evaporatePheromone() {
        for (int i = 0; i < graph.n; i++)
            for (int j = 0; j < graph.n; j++)
                pheromone[i][j] *= (1 - rho);
    }

    private void depositPheromone(Ant[] ants) {
        for (Ant ant : ants) {
            double depositAmount = Q / ant.tourLength;

            for (int i = 0; i < graph.n - 1; i++) {
                int a = ant.tour[i];
                int b = ant.tour[i + 1];
                pheromone[a][b] += depositAmount;
            }
            // Return edge
            pheromone[ant.tour[graph.n - 1]][ant.tour[0]] += depositAmount;
        }
    }
}
