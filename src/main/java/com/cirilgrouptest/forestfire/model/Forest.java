package com.cirilgrouptest.forestfire.model;

import java.util.ArrayList;
import java.util.List;

public class Forest {
    private final int width;
    private final int height;
    private final Tree[][] grid;

    public Forest(int width, int height){
        this.width = width;
        this.height = height;
        this.grid = new Tree[width][height];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = Tree.ALIVE;
            }
        }
    }

    public int getWidth()  { return width; }
    public int getHeight() { return height; }

    public Tree getTree(int x, int y) {
        return grid[x][y];
    }

    public void setTree(int x, int y, Tree tree) {
        grid[x][y] = tree;
    }

    public List<int[]> getBurningTrees() {
        List<int[]> result = new ArrayList<>();
        for (int x = 0; x < width; x++)
            for (int y = 0; y < height; y++)
                if (grid[x][y].isBurning())
                    result.add(new int[]{x, y});
        return result;
    }

    public boolean hasNoBurningTrees() {
        return getBurningTrees().isEmpty();
    }

    public List<int[]> getAdjacentTrees(int x, int y) {
        List<int[]> adjacentTrees = new ArrayList<>();
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] d : directions) {
            int adjacentX = x + d[0];
            int adjacentY = y + d[1];
            if (isInGrid(adjacentX, adjacentY)) {
                adjacentTrees.add(new int[]{adjacentX, adjacentY});
            }
        }
        return adjacentTrees;
    }

    public boolean isInGrid(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    @Override
    public String toString() {
        String result = "";
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                switch (grid[x][y]) {
                    case BURNING:
                        result += "🟥";
                        break;
                    case ASH:
                        result += "⬛";
                        break;
                    default:
                        result += "🟩";
                        break;
                }
            }
            result += "\n";
        }
        return result;
    }
}
