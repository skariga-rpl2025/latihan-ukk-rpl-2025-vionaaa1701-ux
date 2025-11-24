/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan4PBOEnkapsulasi1;

/**
 *
 * @author vanessa
 */
public class Karyawan {
    private String NIP;
    private String nama;
    private String divisi;
    
    public void setNIP(String NIP) {
        this.NIP = NIP;
    }
    
    public String getNIP() {
        return this.NIP;
    }
    
    public void setnama(String nama) {
        this.nama = nama;
    }
    
    public String getnama() {
        return this.nama;
    }
    
    public void setDivinisi(String divisi) {
        this.divisi = divisi;
    }
    
    public String getDivisi() {
        return this.divisi;
    }
    
}
