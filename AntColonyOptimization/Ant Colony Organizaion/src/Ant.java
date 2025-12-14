import java.util.Arrays;
import java.util.Random;

    public class Ant {
        private final Graph graph;
        private final double[][] pheromone;
        private final double alpha;
        private final double beta;
        private final Random rand;

        public int[] tour;
        public double tourLength;

        public Ant(Graph graph, double[][] pheromone, double alpha, double beta, Random rand) {
            this.graph = graph;
            this.pheromone = pheromone;
            this.alpha = alpha;
            this.beta = beta;
            this.rand = rand;
            this.tour = new int[graph.n];
        }

        public void constructTour() {
            boolean[] visited = new boolean[graph.n];
            int start = rand.nextInt(graph.n);
            tour[0] = start;
            visited[start] = true;

            for (int step = 1; step < graph.n; step++) {
                int current = tour[step - 1];
                int next = selectNextCity(current, visited);
                tour[step] = next;
                visited[next] = true;
            }

            computeTourLength();
        }

        private int selectNextCity(int city, boolean[] visited) {
            double[] probs = new double[graph.n];
            double sum = 0.0;

            // Compute probabilities
            for (int j = 0; j < graph.n; j++) {
                if (!visited[j]) {
                    double tau = Math.pow(pheromone[city][j], alpha);
                    double eta = Math.pow(1.0 / graph.distance(city, j), beta);
                    probs[j] = tau * eta;
                    sum += probs[j];
                }
            }

            // Roulette wheel selection
            double r = rand.nextDouble() * sum;
            double cumulative = 0.0;
            for (int j = 0; j < graph.n; j++) {
                if (!visited[j]) {
                    cumulative += probs[j];
                    if (cumulative >= r)
                        return j;
                }
            }

            // Shouldn't reach here
            throw new RuntimeException("No next city found.");
        }

        private void computeTourLength() {
            tourLength = 0.0;
            for (int i = 0; i < graph.n - 1; i++) {
                tourLength += graph.distance(tour[i], tour[i + 1]);
            }
            // Return to start
            tourLength += graph.distance(tour[graph.n - 1], tour[0]);
        }
    }


