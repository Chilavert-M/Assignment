
import java.sql.SQLOutput;
import java.util.Scanner;

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    //Registration
    Registration registration = new Registration();
    registration.register();

    int choice;

    //A Welcome message is displayed before entering the application
    System.out.println("------------------------------------------");
    System.out.println("----------WELCOME TO THE MEDICAL CENTRE----------");
    System.out.println("--------------------------------------------");

    System.out.println();

    int menuChoice = 0;

    while (menuChoice != 5) {
        System.out.println("1) Register a new patient");
        System.out.println("2) Search for a patient using the patient ID");
        System.out.println("3) Update an existing patients details");
        System.out.println("4) Delete a patient");
        System.out.println("5) Display all registered patients");
        System.out.print("Choose an option: ");
        menuChoice = Integer.parseInt(scanner.nextLine());

        if (menuChoice == 1) {

            //Register new patient
            registration.register();

        } else if (menuChoice == 2) {

            //Search for a patient using the patient ID
            System.out.print("Enter the Patient ID: ");
            int patientID = Integer.parseInt(scanner.nextLine());

            StoredPatients.searchPatient(patientID);

        } else if (menuChoice == 3) {

        }
    }
}