/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1;

import com.mycompany.lab1.model.*;
import com.mycompany.lab1.output.*;
import com.mycompany.lab1.parsers.*;
import java.util.*;
import java.io.*;

/**
 *
 * @author admin
 */

public class MissionManager {
    private final ParserFactory parserFactory;
    private final Scanner scanner;
    private Summary currentSummary;
    
    public MissionManager() {
        this.parserFactory = ParserFactory.getInstance();
        this.scanner = new Scanner(System.in);
        this.currentSummary = new BaseSummary();
    }
    
    public void start() {
        System.out.println("Локальный анализатор миссий магов");
        
        while (true) {
            System.out.println("\n1. Анализ одного файла");
            System.out.println("2. Анализ папки");
            System.out.println("3. Сменить тип отчета (текущий: " + currentSummary.getType() + ")");
            System.out.println("4. Выход");
            System.out.print("Выберите действие: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            if (choice == 1) {
                analyzeSingleFile();
            } else if (choice == 2) {
                analyzeResourcesFolder();
            } else if (choice == 3) {
                changeReportType();
            } else if (choice == 4) {
                System.out.println("Выход из программы");
                break;
            } else {
                System.out.println("Неверный выбор");
            }
        }
        
        scanner.close();
    }
    
    private void changeReportType() {
        System.out.println("\nВыберите тип отчета:");
        System.out.println("1. Базовый");
        System.out.println("2. Развернутый");
        System.out.print("Ваш выбор: ");
        
        int choice = Integer.parseInt(scanner.nextLine());
        
        if (choice == 1) {
            currentSummary = new BaseSummary();
            System.out.println("Тип отчета: базовый");
        } else if (choice == 2) {
            currentSummary = new DetailedSummaryDecorator(new BaseSummary());
            System.out.println("Тип отчета: развернутый");
        } else {
            System.out.println("Неверный выбор");
        }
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
                currentSummary.print(mission);
            } catch (IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
    
    private void analyzeResourcesFolder() {
        System.out.print("Введите путь к папке: ");
        String folderPath = scanner.nextLine().trim();
        File resourcesFolder = new File(folderPath);

        if (!resourcesFolder.exists() || !resourcesFolder.isDirectory()) {
            System.out.println("Папка не найдена: " + folderPath);
            return;
        }

        File[] files = resourcesFolder.listFiles();
        if (files.length == 0) {
            System.out.println("Папка пуста");
            return;
        }
    
        for (File file : files) {
            MissionParser parser = parserFactory.getParser(file);
            if (parser != null) {
                try {
                    Mission mission = parser.parse(file);
                    currentSummary.print(mission);
                } catch (Exception e) {
                    System.out.println("Ошибка в файле " + file.getName() + ": " + e.getMessage());
                }
            }
        }
    }
}