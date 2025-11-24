/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan2;

import java.util.Scanner;

/**
 *
 * @author vanessa
 */
public class ProgramVotingOsis {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        int suaraA =0;
        int suaraB =0;
        String pilihan ="";
        
        System.out.println("===Program Quick Count Ketua Osis===");
        System.out.println("Kandidat A dan Kandidat B ");
        System.out.println("Ketik 'selesai' untuk berhenti.");
        
        //perulangan untuk input suara
        while(true) {
            System.out.print("Masukkan pilihan anada(A/B) atau 'selesai'");
            
            pilihan = input.nextLine();
            
            //jika user mengetik 'selesai',keluar dari loop
            if(pilihan.equalsIgnoreCase("selesai")) {
                break;
            }
            
            //cek pilihan 
            if(pilihan.equalsIgnoreCase("A")) {
                suaraA++;
            }else if (pilihan.equalsIgnoreCase("B")){
                suaraB++;
            }else{
                System.out.println("input tidak valid! Masukkan hanya A,B, atau selesai.");
            }
        }
        
        //Menampilkan hasil
        System.out.println("\n===HASIL QUICK COUNT===");
        System.out.println("Total Suara Kandidat A :"+ suaraA);
        System.out.println("Total suara Kandidat B  :" + suaraB);
        
        input.close();
            
        }
    }
    

