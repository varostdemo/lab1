/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.parsers;

import com.mycompany.lab1.model.Mission;
import java.io.File;
import java.io.IOException;
import tools.jackson.databind.ObjectMapper;


/**
 *
 * @author admin
 */
public class JsonParser extends MissionParser {
    @Override
    public Mission parse(File file) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(file, Mission.class);
    }
}