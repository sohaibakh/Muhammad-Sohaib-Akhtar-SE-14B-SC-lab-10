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
public class ConcreteVerticesGraph implements Graph<String> {
    
    private final List<Vertex> vertices = new ArrayList<>();
    
    // Abstraction function:
    //   Represents a weighted directed graph where vertices is a list of Vertex objects,
    //   each containing a label and its outgoing edges with weights
    // Representation invariant:
    //   - All vertex labels are unique
    //   - All edge weights are positive (> 0)
    // Safety from rep exposure:
    //   - vertices is private and final
    //   - All methods return defensive copies of internal data
    
    public ConcreteVerticesGraph() {
        checkRep();
    }
    
    private void checkRep() {
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices) {
            assert !labels.contains(v.getLabel()) : "duplicate vertex labels";
            labels.add(v.getLabel());
        }
    }
    
    @Override public boolean add(String vertex) {
        for (Vertex v : vertices) {
            if (v.getLabel().equals(vertex)) {
                return false;
            }
        }
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }
    
    @Override public int set(String source, String target, int weight) {
        assert weight >= 0 : "weight must be non-negative";
        
        // Ensure vertices exist
        add(source);
        add(target);
        
        // Find source vertex and set edge
        for (Vertex v : vertices) {
            if (v.getLabel().equals(source)) {
                int previousWeight = v.setTarget(target, weight);
                checkRep();
                return previousWeight;
            }
        }
        
        checkRep();
        return 0;
    }
    
    @Override public boolean remove(String vertex) {
        // Remove the vertex from the list
        boolean removed = vertices.removeIf(v -> v.getLabel().equals(vertex));
        
        // Remove all edges to this vertex from other vertices
        if (removed) {
            for (Vertex v : vertices) {
                v.removeTarget(vertex);
            }
        }
        
        checkRep();
        return removed;
    }
    
    @Override public Set<String> vertices() {
        Set<String> result = new HashSet<>();
        for (Vertex v : vertices) {
            result.add(v.getLabel());
        }
        return result;
    }
    
    @Override public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Vertex v : vertices) {
            Map<String, Integer> targets = v.getTargets();
            if (targets.containsKey(target)) {
                result.put(v.getLabel(), targets.get(target));
            }
        }
        return result;
    }
    
    @Override public Map<String, Integer> targets(String source) {
        for (Vertex v : vertices) {
            if (v.getLabel().equals(source)) {
                return new HashMap<>(v.getTargets());
            }
        }
        return new HashMap<>();
    }
    
    @Override public String toString() {
        return "ConcreteVerticesGraph with " + vertices.size() + " vertices";
    }
    
}

/**
 * Represents a vertex in a directed weighted graph with outgoing edges.
 * Mutable.
 * This class is internal to the rep of ConcreteVerticesGraph.
 * 
 * <p>PS2 instructions: the specification and implementation of this class is
 * up to you.
 */
class Vertex {
    
    private final String label;
    private final Map<String, Integer> targets;
    
    // Abstraction function:
    //   Represents a vertex with label and a map of outgoing edges to target vertices with weights
    // Representation invariant:
    //   - label is non-null
    //   - all weights in targets are positive (> 0)
    // Safety from rep exposure:
    //   - label is private, final, and immutable
    //   - targets is private and final, methods return defensive copies
    
    public Vertex(String label) {
        this.label = label;
        this.targets = new HashMap<>();
        checkRep();
    }
    
    private void checkRep() {
        assert label != null : "label cannot be null";
        for (Integer weight : targets.values()) {
            assert weight > 0 : "all weights must be positive";
        }
    }
    
    /**
     * Get the label of this vertex.
     * @return the label
     */
    public String getLabel() {
        return label;
    }
    
    /**
     * Set or remove an edge from this vertex to target.
     * @param target the target vertex label
     * @param weight the weight (0 to remove, positive to set)
     * @return the previous weight, or 0 if no edge existed
     */
    public int setTarget(String target, int weight) {
        int previousWeight = targets.getOrDefault(target, 0);
        if (weight == 0) {
            targets.remove(target);
        } else {
            targets.put(target, weight);
        }
        checkRep();
        return previousWeight;
    }
    
    /**
     * Remove an edge to the target vertex.
     * @param target the target vertex label to remove
     */
    public void removeTarget(String target) {
        targets.remove(target);
        checkRep();
    }
    
    /**
     * Get all targets of this vertex with their weights.
     * @return a map of target labels to weights
     */
    public Map<String, Integer> getTargets() {
        return new HashMap<>(targets);
    }
    
    @Override public String toString() {
        return "Vertex(" + label + ")";
    }
    
}
