/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB6.Abstract1;

/**
 *
 * @author ADVAN
 */
// File: Motor.java
public class Motor extends Kendaraan {
    private final boolean adaKopling;

    // Constructor
    public Motor(String merk, String warna, boolean adaKopling) {
        super(merk, warna);
        this.adaKopling = adaKopling;
    }

    @Override
    public void suaraMesin() {
        System.out.println("Suara mesin motor: Ngeeengng!");
    }

    @Override
    public void caraBergerak() {
        System.out.println("Motor bergerak menyalip kemacetan menggunakan 2 roda.");
    }
    
    @Override
    public void infoKendaraan() {
        super.infoKendaraan();
        System.out.println("Kopling manual: " + (adaKopling ? "Ya" : "Tidak"));
    }
}