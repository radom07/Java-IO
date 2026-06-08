package com.example.pliki.zad03;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedDemo {

    public static void main(String[] args) throws IOException {
        new File("dane").mkdirs();
        File plik = new File("dane/uczniowie.txt");

        // === ZAPIS przez BufferedWriter ===
        BufferedWriter writer = new BufferedWriter(new FileWriter(plik));
        writer.write("Anna Kowalska,5");
        writer.newLine();                  // dodaje znak końca linii zgodny z systemem
        writer.write("Bartek Nowak,3");
        writer.newLine();
        writer.write("Celina Wiśniewska,4");
        writer.newLine();
        writer.close();

        // === ZAPIS przez BufferedWriter z trybem append ===
        BufferedWriter writer2 = new BufferedWriter(new FileWriter(plik, true));
        writer2.write("Damian Kowalski,2");
        writer2.close();

        // === ODCZYT przez BufferedReader linia po linii ===
        BufferedReader reader = new BufferedReader(new FileReader(plik));
        String linia;
        int numer = 1;
        while ((linia = reader.readLine()) != null) {   // null = koniec pliku
            String[] parts = linia.split(",");
            System.out.println(numer + ") " + parts[0] + ": " + parts[1]);
            numer++;
        }
        reader.close();
    }
}
