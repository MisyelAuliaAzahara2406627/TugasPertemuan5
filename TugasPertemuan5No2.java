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
public class TugasPertemuan5No2 {
     // METHOD
    // method untuk menghitung jumlah bilangan ganjil
    public static int hitungJumlahGanjil(int awal, int akhir){
        int jumlah = 0;

        for(int i = awal; i <= akhir; i++){
            if(i % 2 != 0){
                jumlah++;
            }
        }

        return jumlah;
    }

    // method untuk menampilkan bilangan ganjil
    public static void tampilBilanganGanjil(int awal, int akhir){
        System.out.print("Bilangan ganjil: ");

        for(int i = awal; i <= akhir; i++){
            if(i % 2 != 0){
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // INPUT
        // meminta pengguna memasukkan batas awal dan batas akhir
        System.out.print("Masukkan batas awal: ");
        int awal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        int akhir = input.nextInt();

        // PROSES
        // memanggil method untuk menghitung jumlah bilangan ganjil
        int jumlah = hitungJumlahGanjil(awal, akhir);

        // OUTPUT
        // memanggil method untuk menampilkan bilangan ganjil
        tampilBilanganGanjil(awal, akhir);

        // menampilkan jumlah bilangan ganjil
        System.out.println("\nJumlah bilangan ganjil = " + jumlah);

    }
}
