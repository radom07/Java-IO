package com.example.pliki.zad01;

import java.io.File;
import java.io.IOException;

public class FileBasics {

    public static void main(String[] args) throws IOException {
        // File NIE tworzy nic na dysku — to tylko obiekt opisujący ścieżkę.
        File plik = new File("dane/witaj.txt");

        System.out.println("Ścieżka:           " + plik.getPath());
        System.out.println("Bezwzględna:       " + plik.getAbsolutePath());
        System.out.println("Nazwa pliku:       " + plik.getName());
        System.out.println("Katalog rodzica:   " + plik.getParent());
        System.out.println("Czy istnieje?      " + plik.exists());

        // Upewnij się, że katalog istnieje (utworzy "dane/", jeśli go nie ma)
        File katalog = new File("dane");
        if (!katalog.exists()) {
            boolean ok = katalog.mkdirs();
            System.out.println("Utworzono katalog dane/: " + ok);
        }

        // Stwórz pusty plik na dysku
        boolean utworzony = plik.createNewFile();
        System.out.println("Utworzono plik:    " + utworzony);

        // Po utworzeniu odpytaj atrybuty raz jeszcze
        System.out.println("Czy istnieje?      " + plik.exists());
        System.out.println("Czy to plik?       " + plik.isFile());
        System.out.println("Czy to katalog?    " + plik.isDirectory());
        System.out.println("Rozmiar (bajty):   " + plik.length());
        System.out.println("Można czytać?      " + plik.canRead());
        System.out.println("Można pisać?       " + plik.canWrite());

        boolean usuniety = plik.delete();
        System.out.println("Usunięto plik: " + usuniety);
    }
}
