/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab2;

import Bab1.*;

/**
 *
 * @author L E N O V O
 */

// Class LayananPublik digunakan sebagai object class
// Class ini menyimpan data layanan publik seperti nama pemohon, jenis layanan, dan nomor antrian

public class LayananPublik {

    // Atribut untuk menyimpan data layanan
    String namaPemohon;
    String jenisLayanan;
    int nomorAntrian;

    // Constructor
    // Constructor adalah method khusus yang dipanggil saat object dibuat
    // Constructor ini digunakan untuk mengisi nilai awal dari atribut
    public LayananPublik(String namaPemohon, String jenisLayanan, int nomorAntrian) {
        this.namaPemohon = namaPemohon;
        this.jenisLayanan = jenisLayanan;
        this.nomorAntrian = nomorAntrian;
    }

    // Method untuk menampilkan data layanan publik
    public void tampilkanData() {
        System.out.println("Nama Pemohon  : " + namaPemohon);
        System.out.println("Jenis Layanan : " + jenisLayanan);
        System.out.println("Nomor Antrian : " + nomorAntrian);
    }
}