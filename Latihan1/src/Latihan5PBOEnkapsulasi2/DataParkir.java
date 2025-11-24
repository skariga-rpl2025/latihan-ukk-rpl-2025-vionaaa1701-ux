/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan5PBOEnkapsulasi2;

import Latihan4PBOEnkapsulasi1.Karyawan;

/**
 *
 * @author vanessa
 */
public class DataParkir {
    public static void main(String[]args) { 
        
         //Membuat objek kendaraan 
        Kendaraan Kd = new Kendaraan();
        
        //Mengisi data menggunakan setter
        Kd.setnoPolisi("N 1234 AA");
        Kd.setmerk("Toyota Avanza");
        Kd.setTahun("2022");
        
        //Menampilkan data menggunakan getter
        System.out.println("===Data Kerndaraan===");
        System.out.println("No.Polisi   :" + Kd.getnoPolisi());
        System.out.println("Merek       :" + Kd.getmerk());
        System.out.println("Tahun       :" + Kd.getTahun());
    }

    }
    

