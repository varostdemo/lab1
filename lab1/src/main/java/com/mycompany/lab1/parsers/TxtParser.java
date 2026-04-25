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
public class TxtParser implements MissionParser {
    
    @Override
    public Mission parse(File file) throws IOException {
        Mission mission = new Mission();
        String currentSection = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()){
                    continue;
                }
                if (line.startsWith("[") && line.endsWith("]")) {
                    currentSection = line.substring(1, line.length() - 1);
                    continue;
                }
                int separator = line.indexOf('=');
                if (separator == -1){
                    continue;
                }
                String key = line.substring(0, separator).trim();
                String value = line.substring(separator + 1).trim();
                switch (currentSection) {
                    case "MISSION":
                        mapMission(mission, key, value);
                        break;
                    case "CURSE":
                        if (mission.getCurse() == null) {
                            Curse curse = new Curse();
                            mission.setCurse(curse);
                        }
                        mapCurse(mission.getCurse(), key, value);
                        break;
                    default:
                        mapExtra(mission, currentSection, key, value);
                        break;
                }
            }
        }
        return mission;
    }

    private void mapMission(Mission mission, String key, String value) {
        switch (key) {
            case "missionId":
                mission.setMissionId(value);
                break;
            case "date":
                mission.setDate(value);
                break;
            case "location":
                mission.setLocation(value);
                break;
            case "outcome":
                mission.setOutcome(value);
                break;
        }
    }

    private void mapCurse(Curse curse, String key, String value) {
        if (curse == null) return;
        switch (key) {
            case "name":
                curse.setName(value);
                break;
            case "threatLevel":
                curse.setThreatLevel(value);
                break;
        }
    }

    private void mapExtra(Mission mission, String sectionName, String key, String value) {
        Map<String, Object> extraFields = mission.getExtraFields();

        Map<String, Object> sectionMap = (Map<String, Object>) extraFields.computeIfAbsent(
            sectionName, k -> new HashMap<String, Object>()
        );

        List<String> values = (List<String>) sectionMap.computeIfAbsent(
            key, k -> new ArrayList<String>()
        );
        values.add(value);
    }
    
    @Override
    public boolean supports(File file) {
        return file.getName().toLowerCase().endsWith(".txt");
    }
}