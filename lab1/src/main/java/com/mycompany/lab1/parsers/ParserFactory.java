/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.parsers;

import com.mycompany.lab1.creators.BinParserCreator;
import com.mycompany.lab1.creators.XmlParserCreator;
import com.mycompany.lab1.creators.ParserCreator;
import com.mycompany.lab1.creators.TxtParserCreator;
import com.mycompany.lab1.creators.YamlParserCreator;
import com.mycompany.lab1.creators.JsonParserCreator;
import java.io.File;
import java.util.*;

/**
 *
 * @author admin
 */
public class ParserFactory {
    private static ParserFactory instance;
    private final List<ParserCreator> creators;
    
    private ParserFactory() {
        creators = new ArrayList<>();
        creators.add(new JsonParserCreator());
        creators.add(new XmlParserCreator());
        creators.add(new TxtParserCreator());
        creators.add(new YamlParserCreator());
        creators.add(new BinParserCreator());
    }
    
    public static ParserFactory getInstance() {
        if (instance == null) {
            instance = new ParserFactory();
        }
        return instance;
    }
    
    public void registerCreator(ParserCreator creator) {
        creators.add(creator);
    }
    
    public MissionParser getParser(File file) {
        for (ParserCreator creator : creators) {
            if (creator.supports(file)) {
                return creator.createParser();
            }
        }
        return null;
    }
}