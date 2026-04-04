/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.parsers;

import com.mycompany.lab1.model.Mission;
import java.io.File;
import java.io.IOException;
import tools.jackson.dataformat.xml.XmlMapper;


/**
 *
 * @author admin
 */
public class XmlParser extends MissionParser {
    @Override
    public Mission parse(File file) throws IOException {
        XmlMapper mapper = new XmlMapper();
        return mapper.readValue(file, Mission.class);
    }
}