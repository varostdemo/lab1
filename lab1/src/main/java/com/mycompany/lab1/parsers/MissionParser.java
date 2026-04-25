/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.lab1.parsers;

import com.mycompany.lab1.model.Mission;
import java.io.File;
import java.io.IOException;

/**
 *
 * @author admin
 */
public interface MissionParser {
    Mission parse(File file) throws IOException;
    boolean supports(File file);
}