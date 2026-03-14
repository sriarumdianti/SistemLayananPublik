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

// Driver Class digunakan untuk menjalankan program utama
// Class ini akan membuat object dari class LayananPublik

public class MainLayanan {

    public static void main(String[] args) {

        // Membuat object pertama dari class LayananPublik
        // Data langsung dimasukkan melalui constructor
        LayananPublik layanan1 = new LayananPublik(
                "Budi Santoso",
                "Pembuatan KTP",
                1
        );

        // Menampilkan data layanan pertama
        layanan1.tampilkanData();

        System.out.println("--------------------------");

        // Membuat object kedua
        LayananPublik layanan2 = new LayananPublik(
                "Siti Aminah",
                "Pembuatan KK",
                2
        );

        // Menampilkan data layanan kedua
        layanan2.tampilkanData();
    }
}