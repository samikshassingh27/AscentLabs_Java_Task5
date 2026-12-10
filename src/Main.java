public class Main {
    public static void main(String[] args) {
        System.out.println("_________________________");
        System.out.println("| REPORT CARD GENERATOR |");
        System.out.println("_________________________");

        ReportCardGenerator generator = new ReportCardGenerator();

        String inputFile = "input/students.txt";
        String outputFile = "output/report.txt";
        System.out.println("\nReading student records...\n");

        generator.readStudents(inputFile);
        System.out.println("\nGenerating report...\n");

        generator.generateReport(outputFile);
        System.out.println("\nThank you for using Report Card Generator!");
    }
}