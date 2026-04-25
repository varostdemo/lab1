/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.creators;

import com.mycompany.lab1.parsers.MissionParser;
import com.mycompany.lab1.parsers.TxtParser;
import java.io.File;

/**
 *
 * @author admin
 */
public class TxtParserCreator extends ParserCreator {
    
    @Override
    public MissionParser createParser() {
        return new TxtParser();
    }
    
    @Override
    public boolean supports(File file) {
        return file.getName().toLowerCase().endsWith(".txt");
    }
}