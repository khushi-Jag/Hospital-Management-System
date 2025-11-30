/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hms;

/**
 *
 * @author hasham
 */
public class PNode {
    Patient patient;
    PNode next, prev;

    public PNode(Patient patient) {
        this.patient = patient;
        this.next = this.prev = null;
    }
}
