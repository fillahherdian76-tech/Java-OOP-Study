/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB6.Abstract2;

/**
 *
 * @author ADVAN
 */
public class LayangLayang extends BangunDatarSegiEmpat {

    int d1, d2, a, b;
    public LayangLayang(){
        this.d1 = 5;
        this.d2 = 6;
        this.a = 12;
        this.b = 35;
    }
    double luas() {
        return (0.5* d1*d2);
    }

    double keliling() {
        return (2*(a+b));
    }
    
}

