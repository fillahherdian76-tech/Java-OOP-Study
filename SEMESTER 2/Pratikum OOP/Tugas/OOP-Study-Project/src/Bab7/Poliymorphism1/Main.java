/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab7.Poliymorphism1;

/**
 *
 * @author ADVAN
 */
public class Main {
    public static void main(String[] args) {
        Anime a = new Anime();
        a.cari("Naruto");
        a.cari("One Piece", "Adventure");
        a.cari(24);
        a.cari("Attack on Titan", 9.0);
    }
}
