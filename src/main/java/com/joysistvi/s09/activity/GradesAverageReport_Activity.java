package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("       STUDENT ACADEMIC PERFORMANCE TRACKER");
        System.out.println("==============================================");

        System.out.print("Enter total number of students: ");
        int studentCount = input.nextInt();

        System.out.print("Enter total number of subjects: ");
        int subjectCount = input.nextInt();

        input.nextLine();

        String[] students = new String[studentCount];
        String[] subjects = new String[subjectCount];

        double[][] scores = new double[studentCount][subjectCount];

        System.out.println("\n--- SUBJECT REGISTRATION ---");

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Enter subject " + (i + 1) + ": ");
            subjects[i] = input.nextLine();
        }

        for (int i = 0; i < studentCount; i++) {

            System.out.println("\n--- STUDENT " + (i + 1) + " ---");

            System.out.print("Student name: ");
            students[i] = input.nextLine();

            for (int j = 0; j < subjectCount; j++) {
                System.out.print("Score in " + subjects[j] + ": ");
                scores[i][j] = input.nextDouble();
            }

            input.nextLine();
        }

        System.out.println("\n==============================================");
        System.out.println("          ACADEMIC PERFORMANCE REPORT");
        System.out.println("==============================================");

        System.out.printf("%-15s", "Student");

        for (int j = 0; j < subjectCount; j++) {
            System.out.printf("%-15s", subjects[j]);
        }

        System.out.printf("%-15s%n", "Average");

        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < studentCount; i++) {

            double total = 0;

            System.out.printf("%-15s", students[i]);

            for (int j = 0; j < subjectCount; j++) {

                System.out.printf("%-15.2f", scores[i][j]);

                total += scores[i][j];
            }

            double average = total / subjectCount;

            System.out.printf("%-15.2f%n", average);
        }

        System.out.println("==============================================");
        System.out.println("           REPORT GENERATION COMPLETE");
        System.out.println("==============================================");

        input.close();
    }
}
