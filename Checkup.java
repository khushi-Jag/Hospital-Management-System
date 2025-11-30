/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hms;

/**
 *
 * @author hasham
 */
public class Checkup {
   private Doctor doctor;
    private Patient patient;
    private String recommendation;
    private String date;
    private int priority;

    public Checkup(Doctor doctor, Patient patient, String recommendation, String date, int priority) {
        this.doctor = doctor;
        this.patient = patient;
        this.recommendation = recommendation;
        this.date = date;
        this.priority = priority;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public String getDate() {
        return date;
    }

    public int getPriority() {
        return priority;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Checkup[Doctor: " + doctor + ", Patient: " + patient + ", Recommendation: " + recommendation + ", Date: " + date + ", Priority: " + priority + "]";
    }
}
