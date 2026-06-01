/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab7.Polymorphism3;

/**
 *
 * @author ADVAN
 */
public class Persegi extends BangunDatar{
    private final double sisi;
    public Persegi(double sisi) {
        this.sisi = sisi;
    } 
    @Override
    double hitungLuas() {
        return sisi * sisi;
    }
    @Override
    double hitungKeliling() {
        return 4 * sisi;
    } 
}


