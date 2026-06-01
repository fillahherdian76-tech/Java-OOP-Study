/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab7.Poliymorphism1;

/**
 *
 * @author ADVAN
 */

public class Anime {
    void cari(String judul) {
        System.out.println("Mencari anime: " + judul);
    }

    void cari(String judul, String genre) {
        System.out.println("Anime: " + judul + " | Genre: " + genre);
    }

    void cari(int episode) {
        System.out.println("Anime dengan " + episode + " episode");
    }

    void cari(String judul, double rating) {
        System.out.println("Anime: " + judul + " | Rating: " + rating);
    }
}