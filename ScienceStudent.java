import java.util.Scanner;

public class ScienceStudent implements Student {
    private String name;
    private String[] subjectNames = new String[5];
    private double[] subjectMarks = new double[5];
    private double totalMarks;
    private double percentage;

    // Constructor
    public ScienceStudent(String name) {
        this.name = name;
        this.totalMarks = 0;
        this.percentage = 0;
    }

    @Override
    public void calculatePercentage() {
      try(  Scanner scanner = new Scanner(System.in)){
        this.totalMarks = 0; // Reset total marks

        System.out.println("\nEnter 5 Subject Details for Science Student (" + name + "):");
        
        for (int i = 0; i < 5; i++) {
            System.out.print("\nEnter Name for Subject " + (i + 1) + ": ");
            subjectNames[i] = scanner.nextLine();

            System.out.print("Enter Marks for " + subjectNames[i] + " (out of 100): ");
            subjectMarks[i] = scanner.nextDouble();
            scanner.nextLine(); 

            this.totalMarks += subjectMarks[i]; 
        }

        this.percentage = (this.totalMarks / 500.0) * 100;
      }
    }

    public void displayResult() {
        System.out.println("RESULT: SCIENCE STUDENT");
        System.out.println("=================================");
        System.out.println("Student Name : " + name);
        System.out.println("--- Subject Details ---");
        
        for (int i = 0; i < 5; i++) {
            System.out.println((i + 1) + ". " + subjectNames[i] + " : " + subjectMarks[i]);
        }
        
        System.out.println("---------------------------------");
        System.out.println("Total Marks  : " + totalMarks + " / 500");
        System.out.printf("Percentage   : %.2f%%\n", percentage);
        System.out.println("---------------------------------");
    }

}
