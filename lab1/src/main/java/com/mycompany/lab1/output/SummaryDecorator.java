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
public abstract class SummaryDecorator implements Summary {
    private final Summary wrapped;
    
    public SummaryDecorator(Summary wrapped) {
        this.wrapped = wrapped;
    }
    
    @Override
    public void print(Mission mission) {
        wrapped.print(mission);
    }
}