/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mahasiswa;

/**
 *
 * @author ADVAN
 */
public class Data_Matkul {
    // Atribut
    String kode_mk;
    String nama_mk;
    String dosen_pengampu;
    int jml_sks;
    
    // Method Konstruktor
    public Data_Matkul(String kd, String mk, String dsn, int jmlsks) {
        this.kode_mk = kd;
        this.nama_mk = mk;
        this.dosen_pengampu = dsn;
        this.jml_sks = jmlsks;
    }
    
    // Getter Method
    public String getKodeMK() { return kode_mk; }
    public String getNamaMK() { return nama_mk; }
    public String getDosenPengampu() { return dosen_pengampu; }
    public int getJmlSks() { return jml_sks; }
}
