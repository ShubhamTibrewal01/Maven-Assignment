package com.example.library.shapes2d;

public class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Radius must be non-negative");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}
