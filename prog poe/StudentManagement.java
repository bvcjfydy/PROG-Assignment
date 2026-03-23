/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ems;

/**
 *
 * @author Nicollette Bullet
 */

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int age;
    private String id;

    public Student(String name, int age, String id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}

class StudentManager {
    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    public void addStudent(String name, int age, String id) {
        Student student = new Student(name, age, id);
        students.add(student);
    }

    public void displayStudents() {
        System.out.println("Student Report:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}

public class StudentManagementApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        String choice;

        do {
            System.out.println("Enter student name:");
            String name = scanner.nextLine();
            System.out.println("Enter student age:");
            int age = scanner.nextInt();
            scanner.nextLine(); // consume newline
            System.out.println("Enter student ID:");
            String id = scanner.nextLine();

            manager.addStudent(name, age, id);
            System.out.println("Do you want to add another student? (yes/no)");
            choice = scanner.nextLine();
        } while (choice.equalsIgnoreCase("yes"));

        manager.displayStudents();
        scanner.close();
    }
}



