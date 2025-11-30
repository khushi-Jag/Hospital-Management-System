package com.mycompany.hms;
import java.io.*;

public class CheckUpList {
    private CNode head, tail;

    public CheckUpList() {
        head = tail = null;
    }

    public void enqueue(Checkup checkup) {
        CNode newNode = new CNode(checkup);
        if (head == null) {
            head = tail = newNode;
        } else if (head.checkup.getPriority() > checkup.getPriority()) {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        } else {
            CNode current = head;
            while (current.next != null && current.next.checkup.getPriority() <= checkup.getPriority()) {
                current = current.next;
            }
            newNode.next = current.next;
            newNode.prev = current;

            if (current.next != null) {
                current.next.prev = newNode;
            } else {
                tail = newNode;
            }
            current.next = newNode;
        }
    }

    
    public void print() {
        CNode current = head;
        while (current != null) {
            System.out.println(current.checkup);
            current = current.next;
        }
    }

    public void saveToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            CNode current = head;
            while (current != null) {
                writer.write(current.checkup.getDoctor().getId() + "," +
                             current.checkup.getPatient().getId() + "," +
                             current.checkup.getRecommendation() + "," +
                             current.checkup.getDate() + "," +
                             current.checkup.getPriority());
                writer.newLine();
                current = current.next;
            }
            System.out.println("Checkups saved to file successfully.");
        } catch (IOException e) {
            System.err.println("Error saving checkups to file: " + e.getMessage());
        }
    }

    public void loadFromFile(String fileName, DoctorList doctors, PatientList patients) {
        clear(); // Clear the current list to avoid duplicates
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    Doctor doctor = doctors.searchByID(data[0]);
                    Patient patient = patients.searchByID(data[1]);

                    if (doctor != null && patient != null) {
                        Checkup checkup = new Checkup(doctor, patient, data[2], data[3], Integer.parseInt(data[4]));
                        enqueue(checkup);
                    }
                }
            }
            System.out.println("Checkups loaded from file successfully.");
        } catch (IOException e) {
            System.err.println("Error loading checkups from file: " + e.getMessage());
        }
    }

    public void clear() {
        head = tail = null;
    }
}
