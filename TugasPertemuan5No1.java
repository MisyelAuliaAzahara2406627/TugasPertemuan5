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
public class TugasPertemuan5No1 {
    // METHOD
    // method untuk menghitung jumlah deret 1 sampai N
    public static int hitungJumlah(int n){
        int jumlah = 0;

        for(int i = 1; i <= n; i++){
            jumlah = jumlah + i;
        }

        return jumlah;
    }

    // method untuk menampilkan deret angka
    public static void tampilDeret(int n){
        for(int i = 1; i <= n; i++){
            if(i < n){
                System.out.print(i + "+");
            }else{
                System.out.print(i);
            }
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // INPUT
        // meminta pengguna memasukkan nilai N
        System.out.print("Masukkan nilai N: ");
        int n = input.nextInt();

        // PROSES
        // memanggil method untuk menghitung jumlah
        int jumlah = hitungJumlah(n);

        // OUTPUT
        // memanggil method untuk menampilkan deret
        tampilDeret(n);

        // menampilkan hasil penjumlahan
        System.out.println("=" + jumlah);

    }
}
