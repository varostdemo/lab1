/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1;

import com.mycompany.lab1.model.*;
import com.mycompany.lab1.parsers.*;
import java.util.*;
import java.io.*;

/**
 *
 * @author admin
 */

public class MissionManager {
    private final Parser parserFactory;
    private final Scanner scanner;
    
    public MissionManager() {
        this.parserFactory = new Parser();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("Локальный анализатор миссий магов");
        
        while (true) {
            System.out.println("\n1. Анализ одного файла");
            System.out.println("2. Анализ папки resources");
            System.out.println("3. Выход");
            System.out.print("Выберите действие: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            if (choice == 1) {
                analyzeSingleFile();
            } else if (choice == 2) {
                analyzeResourcesFolder();
            } else if (choice == 3) {
                System.out.println("Выход из программы");
                break;
            } else {
                System.out.println("Неверный выбор");
            }
        }
        
        scanner.close();
    }
    
    private void analyzeSingleFile() {
        System.out.print("Введите путь к файлу: ");
        String path = scanner.nextLine().trim();
        File file = new File(path);
        
        if (!file.exists()) {
            System.out.println("Файл не найден");
            return;
        }
        
        MissionParser parser = parserFactory.getParser(file);
        if (parser != null) {
            try {
                Mission mission = parser.parse(file);
                printMissionReport(mission);
            } catch (IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
    
    private void analyzeResourcesFolder() {
        String[] paths = {"src/main/resources", "resources"};
        File resourcesFolder = null;

        for (String path : paths) {
            File f = new File(path);
            if (f.exists() && f.isDirectory()) {
                resourcesFolder = f;
                break;
            }
        }

        if (resourcesFolder == null) {
            System.out.println("Папка resources не найдена");
            return;
        }

        File[] files = resourcesFolder.listFiles();
        if (files.length == 0) {
            System.out.println("Папка resources пуста");
            return;
        }
    
        for (File file : files) {
            MissionParser parser = parserFactory.getParser(file);
            if (parser != null) {
                try {
                    Mission mission = parser.parse(file);
                    printMissionReport(mission);
                } catch (Exception e) {
                    System.out.println("Ошибка в файле " + file.getName() + ": " + e.getMessage());
                }
            }
        }
    }
    
    private void printMissionReport(Mission mission) {
        System.out.println("\nОтчет: ");
        System.out.println("ID: " + mission.getMissionId());
        System.out.println("Дата: " + mission.getDate());
        System.out.println("Локация: " + mission.getLocation());
        System.out.println("Итог: " + mission.getOutcome());
        System.out.println("Ущерб: " + mission.getDamageCost() + " йен");
        
        Curse curse = mission.getCurse();
        if (curse != null) {
            System.out.println("\nПроклятие:");
            System.out.println("  Имя: " + curse.getName());
            System.out.println("  Уровень угрозы: " + curse.getThreatLevel());
        }
        
        List<Sorcerer> sorcerers = mission.getSorcerers();
        if (sorcerers != null && !sorcerers.isEmpty()) {
            System.out.println("\nУчастники:");
            for (Sorcerer s : sorcerers) {
                System.out.println("  " + s.getName() + " [" + s.getRank() + "]");
            }
        }
        
        List<Technique> techniques = mission.getTechniques();
        if (techniques != null && !techniques.isEmpty()) {
            System.out.println("\nТехники:");
            for (Technique t : techniques) {
                System.out.println("  " + t.getName() + " (" + t.getType() + ")");
                System.out.println("    Владелец: " + t.getOwner());
                System.out.println("    Урон: " + t.getDamage());
            }
        }

    }
}