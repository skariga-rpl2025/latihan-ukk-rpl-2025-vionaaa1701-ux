/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan1;

import java.io.InputStreamReader;
import java.util.Scanner;

/**
 *
 * @author vanessa
 */
public class KalkulatorSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner (new InputStreamReader(System.in));
        
        System.out.println("======KALKULATOR SEDERHAN======");
        System.out.println("Pilih Operasi:");
        System.out.println("1.Penjumlahan");
        System.out.println("2.Pengurangan");
        System.out.println("3.Perkalian");
        System.out.println("4.Pembagian");
        System.out.println("Masukkan pilihan (1-4): ");
        int pilihan = input.nextInt();
        
        System.out.print("Masukkan angka pertama:");
        double angka1 = input.nextDouble();
        System.out.print("Masukkan angka kedua:");
        double angka2 = input.nextDouble();
        double hasil;
        
        switch (pilihan) {
            case 1:
                hasil = angka1 + angka2;
                System.out.println("Hasil penjumlahan: " + hasil);
                break;
            case 2:
                hasil = angka1 - angka2;
                System.out.println("Hasil pengurangan: " + hasil);
                break;
            case 3:
                hasil = angka1 * angka2;
                System.out.println("Hasil perkalian: " + hasil);
                break;
            case 4:
                if (angka2 != 0) {
                    hasil = angka1 / angka2;
                    System.out.println("Hasil pembagian: " + hasil);
                }else{
                    System.out.println("Error: pembagian dengan nol tidak diizinkan.");
                }
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }
        input.close();
    }
}
