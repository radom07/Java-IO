package com.example.pliki.sam01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Stream;

public class LicznikSlow {

    public static void main(String[] args) {
        Path sciezka = (args.length > 0) ? Path.of(args[0]) : Path.of("dane/sam01/tekst.txt");

        if (!Files.exists(sciezka)) {
            System.out.println("Błąd: Plik " + sciezka + " nie istnieje.");
            return;
        }

        try (Stream<String> linieStream = Files.lines(sciezka)) {
            List<String> linie = linieStream.toList();

            int liczbaLinii = linie.size();
            int liczbaZnakow = linie.stream()
                    .mapToInt(String::length)
                    .sum();

            List<String> wszystkieSlowa = linie.stream()
                    .filter(linia -> !linia.trim().isEmpty())
                    .flatMap(linia -> Arrays.stream(linia.trim().split("\\s+")))
                    .toList();

            int liczbaSlow = wszystkieSlowa.size();

            String najdluzszeSlowo = wszystkieSlowa.stream()
                    .max(Comparator.comparingInt(String::length))
                    .orElse("(brak)");

            System.out.println("Liczba linii: " + liczbaLinii);
            System.out.println("Liczba słów: " + liczbaSlow);
            System.out.println("Liczba znaków: " + liczbaZnakow);
            System.out.println("Najdłuższe słowo: " + najdluzszeSlowo);

        } catch (IOException e) {
            System.err.println("Błąd podczas odczytu pliku: " + e.getMessage());
        }
    }
}