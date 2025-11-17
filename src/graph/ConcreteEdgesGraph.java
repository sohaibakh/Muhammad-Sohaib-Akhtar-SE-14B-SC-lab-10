package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * An implementation of Graph.
 * 
 * <p>PS2 instructions: you MUST use the provided rep.
 */
public class ConcreteEdgesGraph implements Graph<String> {
    
    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();
    
    // Abstraction function:
    //   Represents a weighted directed graph where vertices contains all vertex labels
    //   and edges contains all directed edges with their weights
    // Representation invariant:
    //   - All edge weights are positive (> 0)
    //   - Each edge's source and target are in vertices
    //   - No duplicate edges (same source and target pair)
    // Safety from rep exposure:
    //   - vertices and edges are private and final
    //   - All methods return defensive copies of internal data
    
    public ConcreteEdgesGraph() {
        checkRep();
    }
    
    private void checkRep() {
        for (Edge edge : edges) {
            assert vertices.contains(edge.getSource()) : "edge source must be in vertices";
            assert vertices.contains(edge.getTarget()) : "edge target must be in vertices";
            assert edge.getWeight() > 0 : "edge weight must be positive";
        }
    }
    
    @Override public boolean add(String vertex) {
        if (vertices.contains(vertex)) {
            return false;
        }
        vertices.add(vertex);
        checkRep();
        return true;
    }
    
    @Override public int set(String source, String target, int weight) {
        assert weight >= 0 : "weight must be non-negative";
        
        // Ensure vertices exist
        add(source);
        add(target);
        
        // Find existing edge
        int previousWeight = 0;
        Edge existingEdge = null;
        for (Edge edge : edges) {
            if (edge.getSource().equals(source) && edge.getTarget().equals(target)) {
                previousWeight = edge.getWeight();
                existingEdge = edge;
                break;
            }
        }
        
        // Remove existing edge if found
        if (existingEdge != null) {
            edges.remove(existingEdge);
        }
        
        // Add new edge if weight is positive
        if (weight > 0) {
            edges.add(new Edge(source, target, weight));
        }
        
        checkRep();
        return previousWeight;
    }
    
    @Override public boolean remove(String vertex) {
        if (!vertices.contains(vertex)) {
            return false;
        }
        
        // Remove vertex
        vertices.remove(vertex);
        
        // Remove all edges involving this vertex
        edges.removeIf(edge -> 
            edge.getSource().equals(vertex) || edge.getTarget().equals(vertex));
        
        checkRep();
        return true;
    }
    
    @Override public Set<String> vertices() {
        return new HashSet<>(vertices);
    }
    
    @Override public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Edge edge : edges) {
            if (edge.getTarget().equals(target)) {
                result.put(edge.getSource(), edge.getWeight());
            }
        }
        return result;
    }
    
    @Override public Map<String, Integer> targets(String source) {
        Map<String, Integer> result = new HashMap<>();
        for (Edge edge : edges) {
            if (edge.getSource().equals(source)) {
                result.put(edge.getTarget(), edge.getWeight());
            }
        }
        return result;
    }
    
    @Override public String toString() {
        return "ConcreteEdgesGraph with " + vertices.size() + " vertices and " + edges.size() + " edges";
    }
    
}

/**
 * Represents a directed edge in a weighted graph.
 * Immutable.
 * This class is internal to the rep of ConcreteEdgesGraph.
 * 
 * <p>PS2 instructions: the specification and implementation of this class is
 * up to you.
 */
class Edge {
    
    private final String source;
    private final String target;
    private final int weight;
    
    // Abstraction function:
    //   Represents a directed edge from source to target with a positive weight
    // Representation invariant:
    //   - source and target are non-null
    //   - weight > 0
    // Safety from rep exposure:
    //   - All fields are private, final, and immutable types
    
    /**
     * Create a new edge.
     * @param source the source vertex label
     * @param target the target vertex label
     * @param weight the positive weight of the edge
     */
    public Edge(String source, String target, int weight) {
        this.source = source;
        this.target = target;
        this.weight = weight;
        checkRep();
    }
    
    private void checkRep() {
        assert source != null : "source cannot be null";
        assert target != null : "target cannot be null";
        assert weight > 0 : "weight must be positive";
    }
    
    /**
     * Get the source vertex of this edge.
     * @return the source vertex label
     */
    public String getSource() {
        return source;
    }
    
    /**
     * Get the target vertex of this edge.
     * @return the target vertex label
     */
    public String getTarget() {
        return target;
    }
    
    /**
     * Get the weight of this edge.
     * @return the weight
     */
    public int getWeight() {
        return weight;
    }
    
    @Override public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
    
}
