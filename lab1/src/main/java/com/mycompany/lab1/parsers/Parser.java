/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.parsers;

import java.io.File;

/**
 *
 * @author admin
 */
public class Parser {
    public MissionParser getParser(File file){
        String fileName = file.getName();

        if (fileName.endsWith(".txt")){
            return new TxtParser();
        }

        if (fileName.endsWith(".json")){
            return new JsonParser();
        }

        if (fileName.endsWith(".xml")){
            return new XmlParser();
        }

        else {
            System.out.println("Неверный формат");
            return null;
        }
    }
}