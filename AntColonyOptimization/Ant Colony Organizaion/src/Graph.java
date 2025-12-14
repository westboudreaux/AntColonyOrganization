public class Graph {
    public final int n;
    public final double[][] dist;

    public Graph(double[][] dist) {
        this.dist = dist;
        this.n = dist.length;
    }

    public double distance(int i, int j) {
        return dist[i][j];
    }
}

