/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.output;

import com.mycompany.lab1.model.Mission;

/**
 *
 * @author admin
 */
public interface Summary {
    void print(Mission mission);
    String getType();
}