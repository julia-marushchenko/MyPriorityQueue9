/**
 * Java program to use removeIf() method for Queue.
 */

package com.mycollections;

import java.util.*;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating a queue of Student
        Queue<Student> queue = new PriorityQueue<>();

        // Creating students
        Student s = new Student(12, "Mandy");
        Student s1 = new Student(1, "Sandy");
        Student s2 = new Student(13, "Wendy");
        Student s3 = new Student(3, "Dan");
        Student s4 = new Student(1, "Bob");
        Student s5 = new Student(19, "Jack");

        // Adding element to the queue
        queue.add(s);
        queue.add(s1);
        queue.add(s2);
        queue.add(s3);
        queue.add(s4);
        queue.add(s5);

        // Printing queue
        System.out.println(queue); // Output: [12 Mandy, 1 Sandy, 13 Wendy, 3 Dan, 1 Bob, 19 Jack]

        // Remove students if their rollNumber is dividable by 3
        queue.removeIf(i -> i.rollNomber % 3 == 0);

        // Printing queue
        System.out.println(queue); // Output: [19 Jack, 1 Sandy, 13 Wendy, 1 Bob]
    }
}

/**
 * Student class
 */
class Student implements Comparable<Student>{

    // Fields of the class.
    int rollNomber;
    String name;

    // Constructor of the class.
    public Student(int rollNomber, String name) {
        this.rollNomber = rollNomber;
        this.name = name;
    }

    // Method to visualise Student instance
    @Override
    public String toString() {
        return  rollNomber + " " + name;
    }

    // Method to sort Student instances
    @Override
    public int compareTo(Student student) {
        return this.rollNomber - rollNomber;
    }

}