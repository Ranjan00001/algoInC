import java.util.ArrayList;
import java.util.List;
/* 
Using this Node would create problems in
1. node contamination due to algorithms because they keep their own states
2. coupling graph topology with nodes
3. Memory overhead

So redeigning it better
 */
@Deprecated
public class GraphNode<T> {

    private List<Edge> edges = new ArrayList<>();
    private int edgeCount = 0;
    private int nodeId = 0;
    private T data;

    private static int id = 0; // can be treated as node's identity

    /* private record Edge(int weight,
                    GraphNode from,
                    GraphNode to,
                    int directed
                ) {} */
    // We can't make this record since it'll get immutable... So making it normal class
    private class Edge {
        int weight;
        GraphNode<T> from;
        GraphNode<T> to;
        int directed;
        Edge(int weight, GraphNode<T> from, GraphNode<T> to, int directed) {
            this.weight = weight;
            this.from = from;
            this.to = to;
            this.directed = directed;
        }

        public String toString() {
            return "from: " + from + "to: " + to + "weight: " + weight;
        }
    }

    GraphNode() {
        nodeId = GraphNode.id++;
    }

    GraphNode(T data) {
        this.nodeId = GraphNode.id++;
        this.data = data;
    }
    @Deprecated
    void addEdge(GraphNode to, int edgeWeight, int directed) {
        Edge edge = new Edge(edgeWeight, this, to, directed);
        this.edges.add(edge);
        this.edgeCount++;
    }
}