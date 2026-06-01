/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB6.Abstract1;

/**
 *
 * @author ADVAN
 */
// File: Main.java
public class Main {
    public static void main(String[] args) {
        // Polimorfisme: Menggunakan referensi Kendaraan untuk membuat objek Mobil dan Motor
        Kendaraan mobilSaya = new Mobil("Toyota Avanza", "Hitam", 4);
        Kendaraan motorSaya = new Motor("Honda CBR", "Merah", true);

        System.out.println("--- Info Mobil ---");
        mobilSaya.infoKendaraan();
        mobilSaya.suaraMesin();
        mobilSaya.caraBergerak();

        System.out.println("\n--- Info Motor ---");
        motorSaya.infoKendaraan();
        motorSaya.suaraMesin();
        motorSaya.caraBergerak();
    }
}
