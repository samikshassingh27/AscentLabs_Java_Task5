import java.io.*;
import java.util.*;

public class ReportCardGenerator {
    private List<Student> students = new ArrayList<>();

    public void readStudents(String inputFile) {
        students.clear();
        try (BufferedReader reader = new BufferedReader(
                new FileReader(inputFile))) {

            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    String[] data = line.split(",", -1);
                    if (data.length != 6) {
                        throw new IllegalArgumentException("Expected name and 5 subject marks.");
                    }
                    String name = data[0].trim();
                    if (name.isEmpty()) {
                        throw new IllegalArgumentException("Student name cannot be empty.");
                    }
                    double[] marks = new double[5];
                    for (int i = 0; i < 5; i++) {
                        marks[i] = Double.parseDouble(
                                data[i + 1].trim());
                        if (!Double.isFinite(marks[i]) || marks[i] < 0 || marks[i] > 100) {
                            throw new IllegalArgumentException("Marks must be between 0 and 100.");
                        }
                    }
                    students.add(new Student(name, marks));
                    System.out.println("Successfully read: " + name);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid marks at line " + lineNumber + ": " + line);
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid data at line " + lineNumber + ": " + e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Input file not found!");
        } catch (IOException e) {
            System.out.println("Error reading input file: " + e.getMessage());
        }
    }

    public void generateReport(String outputFile) {
        if (students.isEmpty()) {
            System.out.println("No valid student records found. Report not generated.");
            return;
        }
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            writer.println("_______________________");
            writer.println("| STUDENT REPORT CARD |");
            writer.println("_______________________");

            double totalPercentage = 0;
            Student topper = students.get(0);

            for (Student student : students) {
                double percentage = student.getPercentage();
                writer.println();
                writer.println("Student Name : " + student.getName());
                writer.printf("Total Marks  : %.2f / 500%n", student.getTotalMarks());
                writer.printf("Percentage   : %.2f%%%n", percentage);
                writer.println("Grade        : " + student.getGrade());
                writer.println("______________________________________________________");
                totalPercentage += percentage;
                if (percentage > topper.getPercentage()) {
                    topper = student;
                }
            }

            double average = totalPercentage / students.size();
            writer.println();
            writer.println("_____________ CLASS SUMMARY _____________");
            writer.printf("Class Average : %.2f%%%n", average);
            writer.println("Class Topper  : " + topper.getName());
            writer.printf("Topper Percentage : %.2f%%%n", topper.getPercentage());
            writer.println("Total Students: " + students.size());
            writer.println("__________________________________________");

            System.out.println("Report generated successfully!");
            System.out.println("Output file: " + outputFile);

        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }
}