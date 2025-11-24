/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan3;

import java.io.InputStreamReader;
import java.util.Scanner;

/**
 *
 * @author vanessa
 */
public class PendaftaranGym {
    public static void main(String[] args) {
        Scanner input = new Scanner (new InputStreamReader(System.in));
        
        int totalAnggota = 0;
        String lagi;
        
        System.out.println("=======Program Pendaftaran Anggota Gym======");
        
        do {
            //Meminta nama anggota
            System.out.print("Masukkan nama anggota: ");
            String nama = input.nextLine();
            totalAnggota++; //tambah jumlah anggota
            
            //Menanyakan apakah ingin daftar lagi
            System.out.print("Daftar anggota lagi? [ya/tidak]>");
            lagi = input.nextLine();
            
        } while (lagi.equalsIgnoreCase("ya"));
        
        //Menampilkan total
        System.out.println("\nTotal anggota yang didaftarkan hari ini: " + totalAnggota);
        
        input.close();
    }
     
}       
        
        

        

        
            
        
    
    

