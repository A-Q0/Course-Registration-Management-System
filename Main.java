import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LinkedList s1 = ReadFile(); // moved file reading logic to a method below
        displayMenu(s1);
    }


    public static LinkedList ReadFile(){

        LinkedList s1 = new LinkedList();

        try{
            FileReader fr = new FileReader("Registered_Students_Data.csv");
            BufferedReader br = new BufferedReader(fr);
            String Line;
            br.readLine(); // skip first line
            while((Line = br.readLine()) != null){
                s1.addStudentFromCvs(Line);
            }
        }

        catch(IOException ex) {
            System.out.println(ex.getMessage());

        }
            return s1;
        }

    public static void displayMenu(LinkedList s1) {
        Scanner input = new Scanner(System.in);
        String choice;

        while (true) {
            System.out.println("Choose an option:");
            System.out.println("A. Add Student.");
            System.out.println("B. Update status.");
            System.out.println("C. Enroll Students.");
            System.out.println("D. Find Student.");
            System.out.println("E. Display infromation.");
            System.out.println("F. Sort waiting list.");
            System.out.println("G. Exit");

            System.out.print("Enter your choice (A-G): ");
            choice = input.nextLine().toUpperCase();

            switch (choice) {
                case "A":
                    System.out.println("Enter student name: ");
                    String Name=input.nextLine();
                    System.out.println("Enter student id: ");
                    String Id=input.nextLine();
                    s1.AddNewStudent(Name,Id);
                    break;

                case "B":

                    System.out.println("Enter the student ID to change his status: ");
                    String updatedStatus = input.nextLine();
                    System.out.println("Enter student new status: ");
                    s1.updateStatus(updatedStatus);
                    break;

                case "C":
                    //enrollStudents(); method
                    System.out.println("Student has been enrolled");
                    break;

                case "D":
                    //Find student by id or name
                    System.out.println("You chose Option D");
                    System.out.println("Enter Name or id number of student: ");
                    String studentData = input.nextLine();
                    s1.findStudent(studentData);
                    break;

                case "E":
                    //Display List of all registered students, list of all students on waiting list, and list of all dropped students
                    System.out.println("You chose Option E");
                    s1.printAll();
                    break;

                case "F":
                    //sort waiting list using a stack
                    System.out.println("You chose Option F");
                    break;

                case "G":
                    System.out.println("Exiting the application.");
                    input.close();
                    return; // Exits the method, ending the application

                default:
                    System.out.println("Invalid choice. Please enter a letter between A and G.");
            }
            System.out.println(); // Print a blank line for readability
        }
    }



}