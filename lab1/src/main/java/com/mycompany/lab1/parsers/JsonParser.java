/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.parsers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.lab1.model.Mission;
import java.io.File;
import java.io.IOException;


/**
 *
 * @author admin
 */
public class JsonParser implements MissionParser {
    private final ObjectMapper mapper = new ObjectMapper();
    
    @Override
    public Mission parse(File file) throws IOException {
        return mapper.readValue(file, Mission.class);
    }
    
    @Override
    public boolean supports(File file) {
        return file.getName().toLowerCase().endsWith(".json");
    }
}