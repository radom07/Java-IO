package com.example.pliki.zad04;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TryWithResourcesDemo {

    public static void main(String[] args) {
        new File("dane").mkdirs();
        File plik = new File("dane/notatka.txt");

        // === ZAPIS — try-with-resources zamyka writer automatycznie ===
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(plik))) {
            writer.write("Pierwsza linia notatki.");
            writer.newLine();
//            if (true)
//                throw new RuntimeException("nagła awaria");
            writer.write("Druga linia notatki.");
            writer.newLine();
            // Brak writer.close() — Java zrobi to za nas po wyjściu z try.
        } catch (IOException e) {
            System.err.println("Błąd zapisu: " + e.getMessage());
        }

        // === ODCZYT — try-with-resources również ===
        try (BufferedReader reader = new BufferedReader(new FileReader(plik))) {
            String linia;
            while ((linia = reader.readLine()) != null) {
                System.out.println(linia);
            }
        } catch (IOException e) {
            System.err.println("Błąd odczytu: " + e.getMessage());
        }

        try (BufferedReader r = new BufferedReader(new FileReader("dane/notatka.txt"));
             BufferedWriter w = new BufferedWriter(new FileWriter("dane/kopia.txt"))) {
            String linia;
            while ((linia = r.readLine()) != null) {
                w.write(linia);
                w.newLine();
            }
        } catch (IOException e) {
            System.err.println("Błąd kopiowania: " + e.getMessage());
        }

    }
}
