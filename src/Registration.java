import java.util.Scanner;

public class Registration {
    Scanner scanner =  new Scanner(System.in);

    //Declarations
    int patientID;
    String firstName;
    String lastName;
    int age;
    String gender;
    String medicalCondition;
    String patientCategory;

    public void register(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("-------------------------------------------");
        System.out.println("----------WELCOME TO THE PATIENT REGISTRATION----------");
        System.out.println("--------------------------------------------");


        System.out.println("Please enter the patients ID: ");
        patientID = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Please enter the patients first name: ");
        firstName = scanner.nextLine();

        System.out.println("Please enter the patients last name: ");
        lastName = scanner.nextLine();

        System.out.println("Please enter the patients age: ");
        age = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Please enter the patients gender(Select either male or female): ");
        gender = scanner.nextLine();

        while(!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female")) {
            System.out.println("The gender that you have selected is invalid. Please try again: ");
            gender = scanner.nextLine();
        }
        System.out.println("The gender that you have selected is valid");


        System.out.println("Please enter the patients medical condition: ");
        medicalCondition = scanner.nextLine();

        System.out.println("Please enter the patients category(Choose between Inpatient, Outpatient, or Emergency): ");
        patientCategory = scanner.nextLine();

        System.out.println("\n Registration Complete!\n");

    }

}