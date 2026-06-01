/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab4.Enskapsulasi3;

/**
 *
 * @author ADVAN
 */
public class HitungLimas {
    
    private double LuasAlas;   // a. LuasAlas → private
    public double tinggi;      // b. tinggi → public
    double volume;             // c. volume → default

    // Setter untuk LuasAlas (private)
    public void setLuasAlas(double LuasAlas) {
        this.LuasAlas = LuasAlas;
    }

    // Getter untuk LuasAlas (private)
    public double getLuasAlas() {
        return LuasAlas;
    }

    // Method volumeLimas → hak akses default
    public double volumeLimas() {
        volume = (1.0 / 3.0) * LuasAlas * tinggi;
        return volume;
    }

    public Object VolumeLimas() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
