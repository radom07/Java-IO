package com.example.pliki.zad09;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class FilesLinesDemo {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("dane"));
        Path plik = Path.of("dane/log.txt");

        // === Najpierw wygenerujmy spory plik logów ===
        List<String> logi = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            String poziom = (i % 7 == 0) ? "ERROR"
                    : (i % 3 == 0) ? "WARN"
                      : "INFO";
            logi.add("2024-01-01 10:" + String.format("%02d", i % 60)
                    + ":00 " + poziom + " Zdarzenie #" + i);
        }
        Files.write(plik, logi);
        System.out.println("Wygenerowano " + logi.size() + " linii logów.\n");

        // === ZLICZANIE bez wczytywania całego pliku do pamięci ===
        long liczbaErrorow;
        try (Stream<String> linie = Files.lines(plik)) {
            liczbaErrorow = linie.filter(l -> l.contains("ERROR")).count();
        }
        System.out.println("Liczba ERROR-ów: " + liczbaErrorow);

        // === Pobranie pierwszych 5 ostrzeżeń ===
        System.out.println("\nPierwsze 5 ostrzeżeń (WARN):");
        try (Stream<String> linie = Files.lines(plik)) {
            linie.filter(l -> l.contains("WARN"))
                    .limit(5)
                    .forEach(l -> System.out.println("  " + l));
        }

        // === Wypisanie tylko numerów linii zawierających ERROR ===
        System.out.println("\nLinie z ERROR-em (pierwsze 3 numery):");
        int[] numer = {0};   // sprytny trick na licznik w lambdzie
        try (Stream<String> linie = Files.lines(plik)) {
            linie.peek(l -> numer[0]++)
                    .filter(l -> l.contains("ERROR"))
                    .limit(3)
                    .forEach(l -> System.out.println("  linia " + numer[0] + ": " + l));
        }

        long znaki;
        try (Stream<String> linie = Files.lines(plik)) {
            znaki = linie.filter(l -> l.contains("INFO")).mapToInt(String::length).sum();
        }
        System.out.println("\nLinie z INFO: " + znaki);
    }
}
