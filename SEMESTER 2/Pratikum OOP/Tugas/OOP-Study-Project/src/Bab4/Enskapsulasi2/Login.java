/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab4.Enskapsulasi2;

/**
 *
 * @author ADVAN
 */
public class Login {
    private String username, password;
     public String nama;
     
     public Login(){
         nama = "Fillah Akbar Herdian";
         username = "Hilal";
         password = "Hilal123";
     }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
     
    public boolean CekLogin(String Username , String password){
        return username.equals(getUsername())&& password.equals(getPassword());
    } 
}
