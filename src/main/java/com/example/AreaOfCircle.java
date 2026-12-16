
package com.example;

public class AreaOfCircle {

    public double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {

        AreaOfCircle circle = new AreaOfCircle();

        double radius = 5;

        double area = circle.calculateArea(radius);

        System.out.println("Radius of Circle: " + radius);
        System.out.println("Area of Circle: " + area);
    }
}
