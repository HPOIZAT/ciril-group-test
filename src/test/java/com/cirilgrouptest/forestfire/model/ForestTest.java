package com.cirilgrouptest.forestfire.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ForestTest {

    @Test
    void getBurningTreesShouldReturnCorrectCount() {
        Forest forest = new Forest(3, 3);
        forest.setTree(0, 0, Tree.BURNING);
        forest.setTree(1, 1, Tree.BURNING);

        assertEquals(2, forest.getBurningTrees().size());
    }

    @Test
    void adjacentTreesShouldBeInBound() {
        Forest forest = new Forest(3, 3);

        assertEquals(2, forest.getAdjacentTrees(0, 0).size());
        assertEquals(4, forest.getAdjacentTrees(1, 1).size());
    }
}
