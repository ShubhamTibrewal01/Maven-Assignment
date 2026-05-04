package com.example.threeD;

public class Cube {
    private double side;

    public Cube(double side) {
        if (side < 0) throw new IllegalArgumentException("Side must be non-negative");
        this.side = side;
    }

    public double volume() {
        return side * side * side;
    }
}
