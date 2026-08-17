
import org.json.JSONObject;
import org.json.JSONArray;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import static com.sun.management.HotSpotDiagnosticMXBean.ThreadDumpFormat.JSON;

public class StoredPatients{
    private int patientID;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private String patientCategory;
    private static ArrayList<StoredPatients> allPatients = new ArrayList<>();

    //Constructor
    public StoredPatients(int patientID, String firstName, String lastName, int age, String gender, String medicalCondition, String patientCategory){
        this.patientID = patientID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.patientCategory = patientCategory;
    }

    //Display patient details
    public void displayDetails(){
        System.out.println("--------------------------------------------");
        System.out.println("PatientID: " + patientID);
        System.out.println("Patients first name: " + firstName);
        System.out.println("Patients last name: " + lastName);
        System.out.println("Patients age: " + age);
        System.out.println("Patients gender: " + gender);
        System.out.println("Patients medical condition: " + medicalCondition);
        System.out.println("Patients patients category: " + patientCategory);
    }

    //Getters for array operation
    public int getPatientID(){
        return patientID;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public int getAge(){
        return age;
    }

    public String getGender(){
        return gender;
    }

    public String getMedicalCondition(){
        return medicalCondition;
    }

    public String getPatientCategory(){
        return patientCategory;
    }

    // Search for a patient using their Patient ID
    public static void searchPatient(int patientID) {

        // Go through all registered patients
        for (StoredPatients patient : allPatients) {

            // Check if the Patient ID matches
            if (patient.getPatientID() == patientID) {

                System.out.println("\nPatient found!");

                patient.displayDetails();

                return;
            }
        }

        // If no patient with the ID was found
        System.out.println("\nPatient with ID " + patientID + " was not found.");
    }

    //Stored Patients toJSON File
    public static void saveToJSON(String filename) throws IOException {
        JSONArray jsonArray = new JSONArray();

        for (StoredPatients details : allPatients){
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("PatientsID", details.patientID);
            jsonObj.put("Patients first name", details.firstName);
            jsonObj.put("Patients last name", details.lastName);
            jsonObj.put("Patients age", details.age);
            jsonObj.put("Patients gender", details.gender);
            jsonObj.put("Patients medical condition", details.medicalCondition);
            jsonObj.put("Patients Category", details.patientCategory);

        }

        try(FileWriter file = new FileWriter(filename)){
            file.write(jsonArray.toString(4));
            System.out.println("\n " + allPatients.size() + "details saved to " + filename);
        }catch (IOException e){
            System.out.println("Error saving details: " + e.getMessage());
        }
    }



}