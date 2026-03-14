/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab1;

/**
 *
 * @author L E N O V O
 */
    
// Class LayananPublik sebagai Object Class
// Class ini merepresentasikan data layanan publik pada sistem antrian

public class LayananPublik {

    // ===== ATRIBUT =====
    // Variabel yang digunakan untuk menyimpan data layanan publik
    String namaPemohon;
    String jenisLayanan;
    int nomorAntrian;

    // ===== METHOD =====
    // Method untuk menampilkan informasi layanan
    public void tampilkanData() {
        System.out.println("Nama Pemohon   : " + namaPemohon);
        System.out.println("Jenis Layanan  : " + jenisLayanan);
        System.out.println("Nomor Antrian  : " + nomorAntrian);
    }
}
