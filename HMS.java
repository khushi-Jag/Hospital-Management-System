/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hms;
import java.util.Scanner;
/**
 *
 * @author hasham
 */
public class HMS {

    public static void main(String[] args) {
         PatientList patients = new PatientList();
        DoctorList doctors = new DoctorList();
        CheckUpList checkups = new CheckUpList();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Add Checkup");
            System.out.println("4. Search Patient");
            System.out.println("5. Search Doctor");
            System.out.println("6. Print All Patients");
            System.out.println("7. Print All Doctors");
            System.out.println("8. Print All Checkups");
            System.out.println("9. Sort Patients by ID");
            System.out.println("10. Save Patients to File");
            System.out.println("11. Load Patients from File");
            System.out.println("12. Save Doctors to File");
            System.out.println("13. Load Doctors from File");
            System.out.println("14. Save Checkups to File");
            System.out.println("15. Load Checkups from File");
            System.out.println("16. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    String pid = scanner.nextLine();
                    System.out.print("Enter Patient Name: ");
                    String pname = scanner.nextLine();
                    System.out.print("Enter Patient Contact: ");
                    String pcontact = scanner.nextLine();
                    patients.insert(new Patient(pid, pname, pcontact));
                    System.out.println("Patient added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Doctor ID: ");
                    String did = scanner.nextLine();
                    System.out.print("Enter Doctor Name: ");
                    String dname = scanner.nextLine();
                    System.out.print("Enter Doctor Contact: ");
                    String dcontact = scanner.nextLine();
                    System.out.print("Enter Doctor Speciality: ");
                    String speciality = scanner.nextLine();
                    doctors.insert(new Doctor(did, dname, dcontact, speciality));
                    System.out.println("Doctor added successfully.");
                    break;

                case 3:
                    System.out.print("Enter Doctor ID: ");
                    String checkDid = scanner.nextLine();
                    Doctor doc = doctors.searchByID(checkDid);
                    if (doc == null) {
                        System.out.println("Doctor not found.");
                        break;
                    }
                    System.out.print("Enter Patient ID: ");
                    String checkPid = scanner.nextLine();
                    Patient pat = patients.searchByID(checkPid);
                    if (pat == null) {
                        System.out.println("Patient not found.");
                        break;
                    }
                    System.out.print("Enter Recommendation: ");
                    String recommendation = scanner.nextLine();
                    System.out.print("Enter Date: ");
                    String date = scanner.nextLine();
                    System.out.print("Enter Priority (higher number = higher priority): ");
                    int priority = scanner.nextInt();
                    checkups.enqueue(new Checkup(doc, pat, recommendation, date, priority));
                    System.out.println("Checkup added successfully.");
                    break;

                case 4:
                    System.out.print("Enter Patient ID to Search: ");
                    String searchPid = scanner.nextLine();
                    Patient foundPatient = patients.searchByID(searchPid);
                    if (foundPatient == null) {
                        System.out.println("Patient not found.");
                    } else {
                        System.out.println(foundPatient);
                    }
                    break;

                case 5:
                    System.out.print("Enter Doctor ID to Search: ");
                    String searchDid = scanner.nextLine();
                    Doctor foundDoctor = doctors.searchByID(searchDid);
                    if (foundDoctor == null) {
                        System.out.println("Doctor not found.");
                    } else {
                        System.out.println(foundDoctor);
                    }
                    break;

                case 6:
                    System.out.println("All Patients:");
                    patients.print();
                    break;

                case 7:
                    System.out.println("All Doctors:");
                    doctors.print();
                    break;

                case 8:
                    System.out.println("All Checkups:");
                    checkups.print();
                    break;

                case 9:
                   System.out.println("Sorting Patients by ID...");
                   patients.sortById(); // Replace with a valid sorting method if necessary
                   System.out.println("Patients sorted successfully.");
                   break; 

                case 10:
                    System.out.print("Enter file name to save patients: ");
                    String savePatientsFile = scanner.nextLine();
                    patients.saveToFile(savePatientsFile);
                    break;

                case 11:
                    System.out.print("Enter file name to load patients: ");
                    String loadPatientsFile = scanner.nextLine();
                    patients.loadFromFile(loadPatientsFile);
                    break;

                case 12:
                    System.out.print("Enter file name to save doctors: ");
                    String saveDoctorsFile = scanner.nextLine();
                    doctors.saveToFile(saveDoctorsFile);
                    break;

                case 13:
                    System.out.print("Enter file name to load doctors: ");
                    String loadDoctorsFile = scanner.nextLine();
                    doctors.loadFromFile(loadDoctorsFile);
                    break;

                case 14:
                    System.out.print("Enter file name to save checkups: ");
                    String saveCheckupsFile = scanner.nextLine();
                    checkups.saveToFile(saveCheckupsFile);
                    break;

                case 15:
                    System.out.print("Enter file name to load checkups: ");
                    String loadCheckupsFile = scanner.nextLine();
                    checkups.loadFromFile(loadCheckupsFile, doctors, patients);
                    break;

                case 16:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
