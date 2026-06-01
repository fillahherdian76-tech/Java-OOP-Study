/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB6.Abstract2;

/**
 *
 * @author ADVAN
 */
public class Jajargenjang extends BangunDatarSegiEmpat {
    double a,t,b;
    public Jajargenjang(){
        this.a = 8;
        this.t = 3;
        this.b = 9;
    }
    double luas() {
        return (a*t);
    }

    double keliling() {
        return (2*(a+b));
    } 
}

 
