/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab1;

import java.io.UnsupportedEncodingException;

/**
 *
 * @author admin
 */
public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        MissionManager manager = new MissionManager();
        manager.start();
    }
}
