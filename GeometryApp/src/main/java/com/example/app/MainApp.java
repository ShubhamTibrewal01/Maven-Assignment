package com.example.app;

import com.example.library.shapes2d.*;
import com.example.utils.GeometryUtils;
import com.example.threeD.*;

public class MainApp {
    public static void main(String[] args) {
        Shape c = new Circle(5);
        Shape r = new Rectangle(4, 6);

        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());

        System.out.println("Compare Areas: " + GeometryUtils.compareAreas(c.area(), r.area()));

        Cube cube = new Cube(3);
        Sphere sphere = new Sphere(2);

        System.out.println("Cube Volume: " + cube.volume());
        System.out.println("Sphere Volume: " + sphere.volume());
    }
}
