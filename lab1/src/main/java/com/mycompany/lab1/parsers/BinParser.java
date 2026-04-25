/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.parsers;

import com.mycompany.lab1.model.*;
import java.io.*;
import java.util.*;

/**
 *
 * @author admin
 */
public class BinParser implements MissionParser {
    
    @Override
    public Mission parse(File file) throws IOException {
        Mission mission = new Mission();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                if (parts.length == 0) continue;
                
                String key = parts[0];
                
                switch (key) {
                    case "MISSION_CREATED":
                        mission.setMissionId(parts[1]);
                        mission.setDate(parts[2]);
                        mission.setLocation(parts[3]);
                        break;
                        
                    case "CURSE_DETECTED":
                        Curse curse = new Curse();
                        curse.setName(parts[1]);
                        curse.setThreatLevel(parts[2]);
                        mission.setCurse(curse);
                        break;
                        
                    case "SORCERER_ASSIGNED":
                        Sorcerer sorcerer = new Sorcerer();
                        sorcerer.setName(parts[1]);
                        sorcerer.setRank(parts[2]);
                        mission.getSorcerers().add(sorcerer);
                        break;
                        
                    case "TECHNIQUE_USED":
                        Technique technique = new Technique();
                        technique.setName(parts[1]);
                        technique.setType(parts[2]);
                        technique.setOwner(parts[3]);
                        technique.setDamage(Integer.parseInt(parts[4]));
                        mission.getTechniques().add(technique);
                        break;
                        
                    case "TIMELINE_EVENT":
                        Map<String, String> event = new HashMap<>();
                        event.put("timestamp", parts[1]);
                        event.put("type", parts[2]);
                        event.put("description", parts.length > 3 ? parts[3] : "");
                        mission.addField("timelineEvent_" + parts[2], event);
                        break;
                        
                    case "ENEMY_ACTION":
                        Map<String, String> action = new HashMap<>();
                        action.put("type", parts[1]);
                        action.put("description", parts.length > 2 ? parts[2] : "");
                        mission.addField("enemyAction", action);
                        break;
                        
                    case "CIVILIAN_IMPACT":
                        Map<String, String> impact = new HashMap<>();
                        for (int i = 1; i < parts.length; i++) {
                            String[] kv = parts[i].split("=");
                            if (kv.length == 2) {
                                impact.put(kv[0], kv[1]);
                            }
                        }
                        mission.addField("civilianImpact", impact);
                        break;
                        
                    case "MISSION_RESULT":
                        mission.setOutcome(parts[1]);
                        if (parts.length > 2) {
                            String damageStr = parts[2];
                            if (damageStr.contains("=")) {
                                String[] kv = damageStr.split("=");
                                if (kv.length == 2 && kv[0].equals("damageCost")) {
                                    mission.setDamageCost(Integer.parseInt(kv[1]));
                                }
                            } else {
                                mission.setDamageCost(Integer.parseInt(damageStr));
                            }
                        }
                        break;
                }
            }
        }
        return mission;
    }
    
    @Override
    public boolean supports(File file) {
        String name = file.getName().toLowerCase();
        return name.endsWith(".bin") || name.endsWith(".log") || !name.contains(".");
    }
}