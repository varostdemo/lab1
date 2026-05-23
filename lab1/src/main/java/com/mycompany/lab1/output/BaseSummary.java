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
    private final Mission mission;

    public BaseSummary(Mission mission) {
        this.mission = mission;
    }

    @Override
    public String getOutput() {
        StringBuilder sb = new StringBuilder();
        sb.append("Отчет по миссии:\n");
        sb.append("ID: ").append(mission.getMissionId()).append("\n");
        sb.append("Локация: ").append(mission.getLocation()).append("\n");
        sb.append("Дата: ").append(mission.getDate()).append("\n");
        sb.append("Результат: ").append(mission.getOutcome()).append("\n");
        return sb.toString();
    }
}