/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab3.Inheritance3;

/**
 *
 * @author ADVAN
 */
public class Prisma_Segitiga extends Segitiga{
    double t, vol;
    double volumePrisma(){
        vol = (Luas()*t);
        return vol;
    }
}
