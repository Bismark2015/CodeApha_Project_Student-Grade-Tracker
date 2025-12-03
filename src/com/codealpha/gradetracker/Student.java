package com.codealpha.gradetracker;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Student {
    private String name;
    private String id;
    private List<Double> grades;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.grades = new ArrayList<>();
    }

    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
            System.out.println("Grade " + grade + " added successfully!");
        } else {
            System.out.println("Invalid grade: " + grade + ". Must be between 0 and 100.");
        }
    }

    public void removeGrade(int index) {
        if (index >= 0 && index < grades.size()) {
            double removed = grades.remove(index);
            System.out.println("Grade " + removed + " removed successfully!");
        } else {
            System.out.println("Invalid index. Please enter a valid grade number.");
        }
    }

    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return Math.round(sum / grades.size() * 100.0) / 100.0;
    }

    public double getHighestGrade() {
        if (grades.isEmpty()) {
            return 0;
        }
        double highest = grades.get(0);
        for (double grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }
        return highest;
    }

    public double getLowestGrade() {
        if (grades.isEmpty()) {
            return 0;
        }
        double lowest = grades.get(0);
        for (double grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }
        return lowest;
    }

    public String getLetterGrade() {
        double avg = calculateAverage();
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    public void displayAllGrades() {
        if (grades.isEmpty()) {
            System.out.println("No grades recorded yet.");
            return;
        }
        System.out.println("\n=== Grades for " + name + " (ID: " + id + ") ===");
        for (int i = 0; i < grades.size(); i++) {
            System.out.println((i + 1) + ". " + grades.get(i));
        }
    }

    public void displayReport() {
        System.out.println("Grade Report");
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + id);
        System.out.println("Total Grades: " + grades.size());
        
        if (!grades.isEmpty()) {
            System.out.println("Highest Grade: " + getHighestGrade());
            System.out.println("Lowest Grade: " + getLowestGrade());
            System.out.println("Average Grade: " + calculateAverage());
            System.out.println("Letter Grade: " + getLetterGrade());
        } else {
            System.out.println("No grades available.");
        }
        System.out.println("==================================\n");
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public List<Double> getGrades() {
        return grades;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=====================================\n");
        System.out.println("     STUDENT GRADE TRACKER             ");
        System.out.println("   CodeAlpha Internship Project        ");
        System.out.println("              BY                       ");
        System.out.println("       BISMARK MANKATA                 ");
        System.out.println("=======================================");
        
        
        
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine();
        
        Student student = new Student(name, id);
        
        boolean running = true;
        
        while (running) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Grade");
            System.out.println("2. Remove Grade");
            System.out.println("3. Display All Grades");
            System.out.println("4. Display Grade Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter grade (0-100): ");
                    double grade = scanner.nextDouble();
                    student.addGrade(grade);
                    break;
                    
                case 2:
                    student.displayAllGrades();
                    if (!student.getGrades().isEmpty()) {
                        System.out.print("Enter grade number to remove: ");
                        int index = scanner.nextInt() - 1;
                        student.removeGrade(index);
                    }
                    break;
                    
                case 3:
                    student.displayAllGrades();
                    break;
                    
                case 4:
                    student.displayReport();
                    break;
                    
                case 5:
                    System.out.println("\nThank you for using Grade Tracker!");
                    System.out.println("Developed by: Bismark Mankata");
                    System.out.println("CodeAlpha Java Programming Internship\n");
                    running = false;
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
}