/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hms;

/**
 *
 * @author hasham
 */
public class Doctor {
    private String id;
    private String name;
    private String contact;
    private String speciality;

    public Doctor(String id, String name, String contact, String speciality) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.speciality = speciality;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    @Override
    public String toString() {
        return "Doctor[ID: " + id + ", Name: " + name + ", Contact: " + contact + ", Speciality: " + speciality + "]";
    }
}

