/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bab1;

/**
 *
 * @author L E N O V O
 */

// Driver Class
// Class ini digunakan untuk menjalankan program utama

public class MainLayanan {

    public static void main(String[] args) {

        // Membuat object dari class LayananPublik
        LayananPublik layanan1 = new LayananPublik();

        // Mengisi nilai atribut secara langsung
        layanan1.namaPemohon = "Budi Santoso";
        layanan1.jenisLayanan = "Pembuatan KTP";
        layanan1.nomorAntrian = 1;

        // Memanggil method untuk menampilkan data
        layanan1.tampilkanData();

        System.out.println("----------------------------");

        // Membuat object kedua
        LayananPublik layanan2 = new LayananPublik();

        // Mengisi data object kedua
        layanan2.namaPemohon = "Siti Aminah";
        layanan2.jenisLayanan = "Pembuatan KK";
        layanan2.nomorAntrian = 2;

        // Menampilkan data layanan kedua
        layanan2.tampilkanData();
    }
}