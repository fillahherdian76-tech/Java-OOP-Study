/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab4.Enskapsulasi1;

/**
 *
 * @author ADVAN
 */
public class MainSegitiga {
   public static void main(String[] args) {
        Segitiga segitiga = new Segitiga();
        segitiga.tinggi = 8;
        segitiga.setAlas(5);
        System.out.println("Luas Segitiga = "+ Double.toString(segitiga.Luas()));
    }
}
