package com.mycompany.hms;
import java.io.*;

public class PatientList {
    private PNode head, tail;

    public PatientList() {
        head = tail = null;
    }

    public void insert(Patient patient) {
        PNode newNode = new PNode(patient);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public Patient searchByID(String id) {
        PNode current = head;
        while (current != null) {
            if (compareIds(current.patient.getId(), id)) { 
                return current.patient;
            }
            current = current.next;
        }
        return null;
    }

    public void print() {
        PNode current = head;
        while (current != null) {
            System.out.println(current.patient);
            current = current.next;
        }
    }

    public void sortById() {
        if (head == null || head.next == null) return;

        boolean swapped;
        do {
            swapped = false;
            PNode current = head;

            while (current.next != null) {
                if (compareIdsGreater(current.patient.getId(), current.next.patient.getId())) { 
                    Patient temp = current.patient;
                    current.patient = current.next.patient;
                    current.next.patient = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }     
    
    
    /*
    public void sortById() {
        head = mergeSort(head);
        updateTail(); // Update the tail pointer after sorting
    }

    private PNode mergeSort(PNode head) {
        if (head == null || head.next == null) {
            return head; // Base case: empty list or single node
        }

        // Split the list into two halves
        PNode middle = getMiddle(head);
        PNode nextToMiddle = middle.next;

        middle.next = null; // Disconnect the two halves

        // Sort both halves recursively
        PNode left = mergeSort(head);
        PNode right = mergeSort(nextToMiddle);

        // Merge the sorted halves
        return merge(left, right);
    }

    private PNode merge(PNode left, PNode right) {
        // Dummy node to simplify merging
        PNode dummy = new PNode(null);
        PNode current = dummy;

        while (left != null && right != null) {
            if (left.patient.getId().compareTo(right.patient.getId()) <= 0) {
                current.next = left;
                left.prev = current; // Maintain doubly linked structure
                left = left.next;
            } else {
                current.next = right;
                right.prev = current;
                right = right.next;
            }
            current = current.next;
        }

        // Attach the remaining nodes
        if (left != null) {
            current.next = left;
            left.prev = current;
        } else if (right != null) {
            current.next = right;
            right.prev = current;
        }

        return dummy.next; // Return the head of the sorted list
    }

    private PNode getMiddle(PNode head) {
        if (head == null) return null;

        PNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow; // Slow pointer gives the middle node
    }

    private void updateTail() {
        PNode current = head;
        while (current != null && current.next != null) {
            current = current.next;
        }
        tail = current; // Update the tail to the last node
    }
*/
          private boolean compareIds(String id1, String id2) {
        if (id1 == null || id2 == null) return false;
        if (id1.length() != id2.length()) return false;
        for (int i = 0; i < id1.length(); i++) {
            if (id1.charAt(i) != id2.charAt(i)) return false;
        }
        return true;
    }

    
           private boolean compareIdsGreater(String id1, String id2) {
        if (id1 == null || id2 == null) return false;
        int minLength = Math.min(id1.length(), id2.length());
        for (int i = 0; i < minLength; i++) {
            if (id1.charAt(i) > id2.charAt(i)) return true;
            if (id1.charAt(i) < id2.charAt(i)) return false;
        }
        return id1.length() > id2.length();
    }
    public void saveToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            PNode current = head;
            while (current != null) {
                writer.write(current.patient.getId() + "," +
                             current.patient.getName() + "," +
                             current.patient.getContact());
                writer.newLine();
                current = current.next;
            }
            System.out.println("Patients saved to file successfully.");
        } catch (IOException e) {
            System.err.println("Error saving patients to file: " + e.getMessage());
        }
    }

    public void loadFromFile(String fileName) {
        clear(); 
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    Patient patient = new Patient(data[0], data[1], data[2]);
                    insert(patient);
                }
            }
            System.out.println("Patients loaded from file successfully.");
        } catch (IOException e) {
            System.err.println("Error loading patients from file: " + e.getMessage());
        }
    }

    public void clear() {
        head = tail = null;
    }

    
    
}
