/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import java.util.Collections;
import java.util.Set;
import java.util.Map;

import org.junit.Test;

/**
 * Tests for instance methods of Graph.
 *
 * <p>PS2 instructions: you MUST NOT add constructors, fields, or non-@Test
 * methods to this class, or change the spec of {@link #emptyInstance()}.
 * Your tests MUST only obtain Graph instances by calling emptyInstance().
 * Your tests MUST NOT refer to specific concrete implementations.
 */
public abstract class GraphInstanceTest {

   
    /*
     * Testing strategy for each Graph<String> instance method:
     *
     * 1. add(vertex)
     *      - Add to empty graph
     *      - Add multiple distinct vertices
     *      - Add duplicate vertex (should return false / no change)
     *
     * 2. set(source, target, weight)
     *      Cases:
     *      - Add new edge where both vertices already exist
     *      - Add new edge where one vertex does NOT exist (should create it)
     *      - Update edge weight from non-zero to different non-zero
     *      - Set weight of existing edge to 0 (delete edge)
     *      - Setting weight 0 for non-existing edge: no change
     *
     * 3. remove(vertex)
     *      - Remove existing vertex
     *      - Remove non-existing vertex (false)
     *      - Ensure edges TO and FROM the removed vertex are deleted
     *
     * 4. vertices()
     *      - Empty graph → empty set
     *      - After adds: vertices present
     *      - After remove: vertex gone
     *
     * 5. sources(target)
     *      - Single incoming edge
     *      - Multiple incoming edges
     *      - No incoming edges → empty map
     *      - After deleting edges/vertices → sources update
     *
     * 6. targets(source)
     *      - Mirror same strategy as sources()
     *
     * These tests ensure conformance to the Graph ADT, independent of any implementation.
     */

    /**
     * Overridden by implementation-specific test classes.
     *
     * @return a new empty graph of the particular implementation being tested
     */
    public abstract Graph<String> emptyInstance();

    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }

    @Test
    public void testInitialVerticesEmpty() {
        assertEquals("expected new graph to have no vertices",
                Collections.emptySet(), emptyInstance().vertices());
    }

    // ==============================================================
    //                      TEST: add()
    // ==============================================================

    @Test
    public void testAddSingleVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertTrue(g.vertices().contains("A"));
    }

    @Test
    public void testAddDuplicateVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertFalse("duplicate add must return false", g.add("A"));
        assertEquals(Set.of("A"), g.vertices());
    }

    @Test
    public void testAddMultipleVertices() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B"); g.add("C");
        assertEquals(Set.of("A", "B", "C"), g.vertices());
    }

    // ==============================================================
    //                      TEST: set()
    // ==============================================================

    @Test
    public void testSetAddNewEdge() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");

        int previous = g.set("A", "B", 5);
        assertEquals(0, previous);
        assertEquals(Map.of("B", 5), g.targets("A"));
        assertEquals(Map.of("A", 5), g.sources("B"));
    }

    @Test
    public void testSetAutoCreateMissingVertices() {
        Graph<String> g = emptyInstance();
        g.set("X", "Y", 10);  // neither vertex existed
        assertEquals(Set.of("X", "Y"), g.vertices());
        assertEquals(Map.of("Y", 10), g.targets("X"));
    }

    @Test
    public void testSetUpdateEdgeWeight() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");
        g.set("A", "B", 3);
        int old = g.set("A", "B", 7);
        assertEquals(3, old);
        assertEquals(Map.of("B", 7), g.targets("A"));
    }

    @Test
    public void testSetDeleteEdge() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");
        g.set("A", "B", 4);

        int old = g.set("A", "B", 0);
        assertEquals(4, old);
        assertEquals(Collections.emptyMap(), g.targets("A"));
        assertEquals(Collections.emptyMap(), g.sources("B"));
    }

    @Test
    public void testSetDeleteNonExistingEdge() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B");

        int old = g.set("A", "B", 0);
        assertEquals(0, old);
        assertEquals(Collections.emptyMap(), g.targets("A"));
    }

    // ==============================================================
    //                      TEST: remove()
    // ==============================================================

    @Test
    public void testRemoveExistingVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.remove("A"));
        assertFalse(g.vertices().contains("A"));
    }

    @Test
    public void testRemoveNonExistingVertex() {
        Graph<String> g = emptyInstance();
        assertFalse(g.remove("Z"));
    }

    @Test
    public void testRemoveVertexRemovesEdges() {
        Graph<String> g = emptyInstance();
        g.add("A"); g.add("B"); g.add("C");

        g.set("A", "B", 5);
        g.set("C", "B", 7);

        g.remove("B");

        assertFalse(g.vertices().contains("B"));
        assertEquals(Collections.emptyMap(), g.targets("A"));
        assertEquals(Collections.emptyMap(), g.sources("C"));
    }

    // ==============================================================
    //               TEST: sources() and targets()
    // ==============================================================

    @Test
    public void testSourcesSingle() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 10);
        assertEquals(Map.of("A", 10), g.sources("B"));
    }

    @Test
    public void testSourcesMultiple() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 1);
        g.set("C", "B", 2);
        g.set("D", "B", 3);
        assertEquals(Map.of("A",1, "C",2, "D",3), g.sources("B"));
    }

    @Test
    public void testTargetsSingle() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 4);
        assertEquals(Map.of("B", 4), g.targets("A"));
    }

    @Test
    public void testTargetsMultiple() {
        Graph<String> g = emptyInstance();
        g.set("A", "X", 1);
        g.set("A", "Y", 2);
        g.set("A", "Z", 3);
        assertEquals(Map.of("X",1, "Y",2, "Z",3), g.targets("A"));
    }

    @Test
    public void testSourcesEmptyOnNoIncoming() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertEquals(Collections.emptyMap(), g.sources("A"));
    }

    @Test
    public void testTargetsEmptyOnNoOutgoing() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertEquals(Collections.emptyMap(), g.targets("A"));
    }
}
