/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB6.Abstract1;

/**
 *
 * @author ADVAN
 */
// File: Mobil.java
public class Mobil extends Kendaraan {
    private final int jumlahPintu;

    // Constructor
    public Mobil(String merk, String warna, int jumlahPintu) {
        super(merk, warna); // Memanggil constructor dari class induk (Kendaraan)
        this.jumlahPintu = jumlahPintu;
    }

    // Mengimplementasikan abstract method suaraMesin
    @Override
    public void suaraMesin() {
        System.out.println("Suara mesin mobil: Vroom vroom!");
    }

    // Mengimplementasikan abstract method caraBergerak
    @Override
    public void caraBergerak() {
        System.out.println("Mobil bergerak menggunakan 4 roda di jalan raya.");
    }

    // Menambahkan detail pada method info
    @Override
    public void infoKendaraan() {
        super.infoKendaraan(); // Memanggil method info dari class induk
        System.out.println("Jumlah Pintu: " + jumlahPintu);
    }
}
