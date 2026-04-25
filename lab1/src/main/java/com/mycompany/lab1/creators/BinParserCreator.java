/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.creators;

import com.mycompany.lab1.parsers.BinParser;
import com.mycompany.lab1.parsers.MissionParser;
import java.io.File;

/**
 *
 * @author admin
 */
public class BinParserCreator extends ParserCreator {
    @Override
    public MissionParser createParser() {
        return new BinParser();
    }
    
    @Override
    public boolean supports(File file) {
        String name = file.getName().toLowerCase();
        return name.endsWith(".bin") || name.endsWith(".log") || !name.contains(".");
    }
}