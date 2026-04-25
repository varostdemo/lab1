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
    
    private static final ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    
    public DetailedSummaryDecorator(Summary wrapped) {
        super(wrapped);
    }
    
    @Override
    public void print(Mission mission) {
        super.print(mission);
        
        if (!mission.getExtraFields().isEmpty()) {
            mission.getExtraFields().forEach((key, value) -> {
                try {
                    String prettyValue = mapper.writeValueAsString(value);
                    System.out.println(key + ": " + prettyValue);
                } catch (Exception e) {
                    System.out.println(key + ": " + value);
                }
            });
        }
        
        if (mission.getDamageCost() > 0) {
            System.out.println("Ущерб: " + String.format("%,d", mission.getDamageCost()) + " йен");
        }
        
        if (mission.getCurse() != null) {
            System.out.println("\nПроклятие:");
            System.out.println("  Имя: " + mission.getCurse().getName());
            if (mission.getCurse().getThreatLevel() != null) {
                System.out.println("  Уровень: " + mission.getCurse().getThreatLevel());
            }
        }

        if (mission.getSorcerers() != null && !mission.getSorcerers().isEmpty()) {
            System.out.println("\nУчастники:");
            for (Sorcerer s : mission.getSorcerers()) {
                System.out.println("  " + s.getName() + (s.getRank() != null ? " [" + s.getRank() + "]" : ""));
            }
        }
        
        if (mission.getTechniques() != null && !mission.getTechniques().isEmpty()) {
            System.out.println("\nТехники:");
            for (Technique t : mission.getTechniques()) {
                System.out.println("  " + t.getName() + (t.getType() != null ? " (" + t.getType() + ")" : ""));
                if (t.getOwner() != null) {
                    System.out.println("    Владелец: " + t.getOwner());
                }
                if (t.getDamage() > 0) {
                    System.out.println("    Урон: " + String.format("%,d", t.getDamage()));
                }
            }
        }
    }
    
    @Override
    public String getType() {
        return "развернутый";
    }
}
