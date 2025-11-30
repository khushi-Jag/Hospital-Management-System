/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hms;

/**
 *
 * @author hasham
 */
public class CNode {
     Checkup checkup;
    CNode next, prev;

    public CNode(Checkup checkup) {
        this.checkup = checkup;
        this.next = this.prev = null;
    }
}
