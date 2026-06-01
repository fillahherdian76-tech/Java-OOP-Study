/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB6.Abstract1;

/**
 *
 * @author ADVAN
 */
// File: Kendaraan.java
public abstract class Kendaraan {
    // Atribut (Properties)
    protected String merk;
    protected String warna;

    // Constructor
    public Kendaraan(String merk, String warna) {
        this.merk = merk;
        this.warna = warna;
    }

    // Abstract method (Metode abstrak, tidak memiliki isi/body)
    // Harus di-override (diimplementasikan) oleh kelas turunannya
    public abstract void suaraMesin();
    public abstract void caraBergerak();

    // Concrete method (Metode biasa yang sudah ada isinya)
    public void infoKendaraan() {
        System.out.println("Merk Kendaraan: " + merk);
        System.out.println("Warna: " + warna);
    }
}
