/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspertemuan5;
    import java.util.Scanner;
/**
 *
 * @author asus
 */
public class TugasPertemuan5No3 {
 // METHOD
    // method untuk menghitung faktorial
    public static int hitungFaktorial(int n){
        int hasil = 1;

        for(int i = n; i >= 1; i--){
            hasil = hasil * i;
        }

        return hasil;
    }

    // method untuk menampilkan bentuk faktorial (n*n-1*...*1)
    public static void tampilFaktorial(int n){
        System.out.print(n + "!=");

        for(int i = n; i >= 1; i--){
            if(i > 1){
                System.out.print(i + "*");
            }else{
                System.out.print(i);
            }
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // INPUT
        // meminta pengguna memasukkan nilai n
        System.out.print("Masukkan nilai n: ");
        int n = input.nextInt();

        // PROSES
        // memanggil method untuk menghitung faktorial
        int hasil = hitungFaktorial(n);

        // OUTPUT
        // memanggil method untuk menampilkan bentuk faktorial
        tampilFaktorial(n);

        // menampilkan hasil faktorial
        System.out.println("=" + hasil);

    }
}
