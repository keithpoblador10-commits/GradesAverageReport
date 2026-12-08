package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = input.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjectCount = input.nextInt();

        input.nextLine();

        String[] students = new String[studentCount];
        String[] subjects = new String[subjectCount];
        double[][] scores = new double[studentCount][subjectCount];

        System.out.println("Enter subject names:");
        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            subjects[i] = input.nextLine();
        }

        for (int i = 0; i < studentCount; i++) {
            System.out.print("Name of Student " + (i + 1) + ": ");
            students[i] = input.nextLine();

            System.out.println("Enter grades for each subject:");
            for (int j = 0; j < subjectCount; j++) {
                System.out.print(subjects[j] + ": ");
                scores[i][j] = input.nextDouble();
            }
            input.nextLine();
        }

        // Calculate column widths dynamically
        int nameWidth = "Student".length();
        for (int i = 0; i < studentCount; i++) {
            if (students[i].length() > nameWidth) nameWidth = students[i].length();
        }

        int[] subjectWidths = new int[subjectCount];
        for (int j = 0; j < subjectCount; j++) {
            subjectWidths[j] = subjects[j].length();
            for (int i = 0; i < studentCount; i++) {
                String scoreStr = String.valueOf((int) scores[i][j]);
                if (scoreStr.length() > subjectWidths[j]) subjectWidths[j] = scoreStr.length();
            }
        }
        int avgWidth = "Average".length();

        // Build border
        StringBuilder border = new StringBuilder("+");
        border.append("-".repeat(nameWidth + 2)).append("+");
        for (int j = 0; j < subjectCount; j++) {
            border.append("-".repeat(subjectWidths[j] + 2)).append("+");
        }
        border.append("-".repeat(avgWidth + 2)).append("+");

        System.out.println("\nGrades Report");
        System.out.println(border);

        // Header row
        System.out.printf("| %-" + nameWidth + "s |", "Student");
        for (int j = 0; j < subjectCount; j++) {
            System.out.printf(" %-" + subjectWidths[j] + "s |", subjects[j]);
        }
        System.out.printf(" %-" + avgWidth + "s |%n", "Average");

        System.out.println(border);

        // Data rows
        for (int i = 0; i < studentCount; i++) {
            double total = 0;
            System.out.printf("| %-" + nameWidth + "s |", students[i]);
            for (int j = 0; j < subjectCount; j++) {
                total += scores[i][j];
                System.out.printf(" %-" + subjectWidths[j] + "s |", (int) scores[i][j]);
            }
            double average = total / subjectCount;
            System.out.printf(" %-" + avgWidth + ".2f |%n", average);
        }

        System.out.println(border);

        input.close();
    }
}
