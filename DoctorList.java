package com.mycompany.hms;
import java.io.*;

public class DoctorList {
    private DNode head, tail;

    public DoctorList() {
        head = tail = null;
    }

    public void insert(Doctor doctor) {
        DNode newNode = new DNode(doctor);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

   public Doctor searchByID(String id) {
    DNode current = head;
    while (current != null) {
        if (compareIds(current.doctor.getId(), id)) { 
            return current.doctor; 
        }
        current = current.next;
    }
    return null; 
}
    public void print() {
        if (head == null) {
            System.out.println("No doctors available.");
            return;
        }
        DNode current = head;
        while (current != null) {
            System.out.println(current.doctor);
            current = current.next;
        }
    }

    public void saveToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            DNode current = head;
            while (current != null) {
                writer.write(current.doctor.getId() + "," +
                             current.doctor.getName() + "," +
                             current.doctor.getContact() + "," +
                             current.doctor.getSpeciality());
                writer.newLine();
                current = current.next;
            }
            System.out.println("Doctors saved to file successfully.");
        } catch (IOException e) {
            System.err.println("Error saving doctors to file: " + e.getMessage());
        }
    }

    public void loadFromFile(String fileName) {
        // Clear the existing list to avoid duplication
        head = tail = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    String id = data[0];
                    String name = data[1];
                    String contact = data[2];
                    String speciality = data[3];
                    Doctor doctor = new Doctor(id, name, contact, speciality);
                    insert(doctor);
                }
            }
            System.out.println("Doctors loaded from file successfully.");
        } catch (IOException e) {
            System.err.println("Error loading doctors from file: " + e.getMessage());
        }
    }

   
    private boolean compareIds(String id1, String id2) {
        if (id1 == null || id2 == null) return false;
        if (id1.length() != id2.length()) return false;
        for (int i = 0; i < id1.length(); i++) {
            if (id1.charAt(i) != id2.charAt(i)) return false;
        }
        return true;
    }
}
