/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tetris;

/**
 *
 * @author carpraesc
 */
public class Shape {
    private Tetrominos pieceShape;
    private int[][] coords;
    
    public Shape() {
      coords = new int[4][2];
      setRandomShape();
    }
    
    private static int[][][] coordsTable = new int[][][]{
        {{0, 0}, {0, 0}, {0, 0}, {0, 0}},
        {{0, -1}, {0, 0}, {-1, 0}, {-1, 1}},
        {{0, -1}, {0, 0}, {1, 0}, {1, 1}},
        {{0, -1}, {0, 0}, {0, 1}, {0, 2}},
        {{-1, 0}, {0, 0}, {1, 0}, {0, 1}},
        {{0, 0}, {1, 0}, {0, 1}, {1, 1}},
        {{-1, -1}, {0, -1}, {0, 0}, {0, 1}},
        {{1, -1}, {0, -1}, {0, 0}, {0, 1}}
    };

    public void setShape(Tetrominos shapeType) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 2; j++) {
                coords[i][j] = coordsTable[shapeType.ordinal()][i][j];
            }
        }
        pieceShape = shapeType;
    }
    
    public Shape copy() {
        Shape shape = new Shape();
        shape.setShape(pieceShape);
        for (int i = 0; i < coords.length; i++) {
            int x = getX(i);
            int y = getY(i);
            shape.setX(i, x);
            shape.setY(i, y);
        }
        return shape;
    }
    
    public void rotateLeft() {
        for (int i = 0; i < coords.length; i++) {
            int x = getX(i);
            int y = getY(i);
            setX(i, y);
            setY(i, -x);
        }
    }
    
    private void setX(int index, int x) {
        coords[index][0] = x;
    }
    
    private void setY(int index, int y) { 
        coords[index][1] = y;
    }
    
    public int getX(int index) {
        return coords[index][0];
    }
    public int getY(int index) {
        return coords[index][1];
    }
    
    public Tetrominos getShape() {
        return pieceShape;
    }
    
    public void setRandomShape() {
      int randomNumber = (int)(Math.random()*7) + 1;
      Tetrominos t = Tetrominos.values()[randomNumber];
      setShape(t); 
    }
    
    public int getMinX() {
        int minX = 5;
        for(int i = 0; i < coords.length; i++) { //Esto irá hasta el 4
            if (coords[i][0] < minX) {
                minX = coords[i][0];
            }
        }
        return minX;
        /*
        int minX = coods[0][0];
        for (int i = 0; i < coords.length; i++) {   MEJOR MANERA DE HACERLO
            if (coords[i][0] < minX) {
            minX = coords[i][0];
            }
        }
        */
    }
    
    public int getMinY() {
        int minY = coords[0][1];
        for(int i = 1; i < coords[0].length; i++) { //Esto irá hasta el 4
            if (coords[i][1] < minY) {
                minY = coords[i][1];
            }
        }
        return minY;
    }
    
    public int getMaxY() {
        int maxY = coords[0][1];
        for (int i = 1; i < coords.length; i++) {
            if (coords[i][1] > maxY) {
                maxY = coords[i][1];
            }
        }
        return maxY;
    }
    
    public int getMaxX() {
        int maxX = coords[0][0];
        for (int i = 1; i < coords.length; i++) {
            if (coords[i][0] > maxX) {
                maxX = coords[i][0];
            }
        }
        return maxX;
    }
    
}
