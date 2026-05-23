/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.output;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.mycompany.lab1.model.*;

/**
 *
 * @author admin
 */
public class DetailedSummaryDecorator extends SummaryDecorator {
    
    private final Mission mission;
    private static final ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    
    public DetailedSummaryDecorator(Summary wrapped, Mission mission) {
        super(wrapped);
        this.mission = mission;
    }
    
    @Override
    public String getOutput() {
        StringBuilder sb = new StringBuilder();
        
        sb.append(super.getOutput());
        
        if (mission.getDamageCost() > 0) {
            sb.append("Ущерб: ").append(String.format("%,d", mission.getDamageCost())).append(" йен\n");
        }
        
        if (mission.getCurse() != null) {
            sb.append("\nПроклятие:\n");
            sb.append("  Имя: ").append(mission.getCurse().getName()).append("\n");
            if (mission.getCurse().getThreatLevel() != null) {
                sb.append("  Уровень: ").append(mission.getCurse().getThreatLevel()).append("\n");
            }
        }
        
        if (mission.getSorcerers() != null && !mission.getSorcerers().isEmpty()) {
            sb.append("\nУчастники:\n");
            for (Sorcerer s : mission.getSorcerers()) {
                sb.append("  ").append(s.getName());
                if (s.getRank() != null) {
                    sb.append(" [").append(s.getRank()).append("]");
                }
                sb.append("\n");
            }
        }
        
        if (mission.getTechniques() != null && !mission.getTechniques().isEmpty()) {
            sb.append("\nТехники:\n");
            for (Technique t : mission.getTechniques()) {
                sb.append("  ").append(t.getName());
                if (t.getType() != null) {
                    sb.append(" (").append(t.getType()).append(")");
                }
                sb.append("\n");
                if (t.getOwner() != null) {
                    sb.append("    Владелец: ").append(t.getOwner()).append("\n");
                }
                if (t.getDamage() > 0) {
                    sb.append("    Урон: ").append(String.format("%,d", t.getDamage())).append("\n");
                }
            }
        }
        
        if (!mission.getExtraFields().isEmpty()) {
            sb.append("\nДОПОЛНИТЕЛЬНЫЕ ДАННЫЕ\n");
            mission.getExtraFields().forEach((key, value) -> {
                try {
                    sb.append(key).append(": ").append(mapper.writeValueAsString(value)).append("\n");
                } catch (Exception e) {
                    sb.append(key).append(": ").append(value).append("\n");
                }
            });
        }
        
        return sb.toString();
    }
}