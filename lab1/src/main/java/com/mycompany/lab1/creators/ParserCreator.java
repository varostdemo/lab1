/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1.creators;

import com.mycompany.lab1.parsers.MissionParser;
import java.io.File;

/**
 *
 * @author admin
 */
public abstract class ParserCreator {
    public abstract MissionParser createParser();
    
    public abstract boolean supports(File file);
}