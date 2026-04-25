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
public class BaseSummary implements Summary {
    
    @Override
    public void print(Mission mission) {
        System.out.println("Отчет по миссии:");
        System.out.println("ID: " + mission.getMissionId());
        System.out.println("Локация: " + mission.getLocation());
        System.out.println("Дата: " + mission.getDate());
        System.out.println("Результат: " + mission.getOutcome());
    }
    
    @Override
    public String getType() {
        return "базовый";
    }
}