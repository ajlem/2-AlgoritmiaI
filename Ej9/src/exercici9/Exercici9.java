/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercici9;

import java.awt.Point;
import peak.PeakImpl;

/**
 * Classe main de l'exercici 9
 * 
 * @author Antoni y Jiasheng
 */
public class Exercici9 {

    /**
     * Mètode main amb una prova
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("prueba main");
        PeakImpl p = new PeakImpl();
        int[]a = {1,2,3,4,7,6};
        Point result =p.peak(a);
        System.out.println("resultado: "+result.getX()+", "+result.getY());
    }
    
}
