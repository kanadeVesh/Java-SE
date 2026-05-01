package com.nit.functionalInterface;
import java.util.Arrays;

public class ComparableTest {
    public static void main(String[] args) {

        Student s1  = new Student("Amit", 57);
        Student s2  = new Student("Rahul", 13);
        Student s3  = new Student("Sneha", 92);
        Student s4  = new Student("Priya", 44);
        Student s5  = new Student("Karan", 18);
        Student s6  = new Student("Neha", 73);
        Student s7  = new Student("Rohan", 5);
        Student s8  = new Student("Sita", 81);
        Student s9  = new Student("Vikas", 29);
        Student s10 = new Student("Ria", 64);

        Student[] student = {s1, s2, s3, s4, s5, s6, s7, s8, s9, s10};

        System.out.println("Before Sorting:");
        for (Student s : student) {
            System.out.println(s);
        }

        Arrays.sort(student); // uses compareTo()

        System.out.println("\nAfter Sorting:");
        for (Student s : student) {
            System.out.println(s);
        }
    }
}


class Student implements Comparable<Student> {

    String name;
    int id;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // sorting logic
    @Override
    public int compareTo(Student other) {
        return this.id - other.id; // ascending order
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", id=" + id + "]";
    }
}
