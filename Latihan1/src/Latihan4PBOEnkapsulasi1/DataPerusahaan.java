/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan4PBOEnkapsulasi1;

/**
 *
 * @author vanessa
 */
public class DataPerusahaan {
    public static void main(String[] args) {
        
        //Membuat objek karyawan 
        Karyawan Kry = new Karyawan();
        
        //Mengisi data menggunakan setter
        Kry.setNIP("K001");
        Kry.setnama("Budi Hartono");
        Kry.setDivinisi("Marketing");
        
        //Menampilkan data menggunakan getter
        System.out.println("===Data Karyawan===");
        System.out.println("NIP    :" + Kry.getNIP());
        System.out.println("Nama    :" + Kry.getnama());
        System.out.println("Divisi   :" + Kry.getDivisi());
    }
}
