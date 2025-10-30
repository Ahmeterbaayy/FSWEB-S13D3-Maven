package org.example;

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("John", "Doe", 20);
        Person person2 = new Person("Jane", "Smith", 15, "jane@example.com", "555-1234", "Istanbul");

        System.out.println("Firstname: " + person1.getFirstName());
        System.out.println("LastName: " + person1.getLastName());
        System.out.println("Age: " + person1.getAge());
        System.out.println("Is Teen: " + person1.isTeen());

        System.out.println("Firstname: " + person2.getFirstName());
        System.out.println("LastName: " + person2.getLastName());
        System.out.println("Age: " + person2.getAge());
        System.out.println("Is Teen: " + person2.isTeen());

        Wall wall = new Wall(5.5, 3.2);
        System.out.println("Wall width: " + wall.getWidth());
        System.out.println("Wall height: " + wall.getHeight());
        System.out.println("Wall area: " + wall.getArea());
        wall.setWidth(-2.0);
        wall.setHeight(-1.0);
        System.out.println("Wall width after setWidth(-2.0): " + wall.getWidth());
        System.out.println("Wall height after setHeight(-1.0): " + wall.getHeight());
    }
}
