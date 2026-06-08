package com.example.pliki.zad10;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

import static java.nio.file.Files.size;

public class ListWalkDemo {

    public static void main(String[] args) throws IOException {
        Path dane = Path.of("dane");
        Files.createDirectories(dane);

        // Wygenerujmy parę plików, żeby było co listować
        Files.writeString(dane.resolve("plik1.txt"), "treść 1");
        Files.writeString(dane.resolve("plik2.txt"), "treść 2");
        Files.writeString(dane.resolve("notatka.md"), "# Notatka");
        Files.createDirectories(dane.resolve("podkatalog"));
        Files.writeString(dane.resolve("podkatalog/glebsze.txt"), "ukryte głębiej");

        // === Files.list — TYLKO bezpośrednia zawartość ===
        System.out.println("=== Files.list (płasko) ===");
        try (Stream<Path> sciezki = Files.list(dane)) {
            sciezki.forEach(p -> System.out.println("  " + p));
        }

        // === Files.walk — REKURENCYJNIE ===
        System.out.println("\n=== Files.walk (rekurencyjnie) ===");
        try (Stream<Path> sciezki = Files.walk(dane)) {
            sciezki.forEach(p -> System.out.println("  " + p));
        }

        // === Filtrowanie: tylko pliki .txt, w całym drzewie ===
        System.out.println("\n=== Tylko pliki .txt (w całym drzewie) ===");
        long ileTxt;
        try (Stream<Path> sciezki = Files.walk(dane)) {
            ileTxt = sciezki
                    .filter(Files::isRegularFile)
                    .sorted(Comparator.comparing(Path::toString, String.CASE_INSENSITIVE_ORDER)) //Posortuj wynik alfabetycznie: dodaj .sorted() po .filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".txt"))
                    .peek(ListWalkDemo::showFileDetails)
                    .count();
        }
        System.out.println("Razem plików .txt: " + ileTxt);

        // === Maksymalna głębokość przy walku ===
        System.out.println("\n=== Files.walk z maxDepth=1 (jak Files.list) ===");
        try (Stream<Path> sciezki = Files.walk(dane, 1)) {
            sciezki.forEach(p -> System.out.println("  " + p));
        }

        // === FSpróbuj Files.walk(Path.of("/"), 2) ===
//        System.out.println("\n=== Files.walk(Path.of(\"/\"), 2) ===");
//        try (Stream<Path> walk = Files.walk(Path.of("/"), 2);) {
//            walk.forEach(p -> System.out.println("  " + p));
//        }
    }

    public static void showFileDetails(Path p) {
        try {
            System.out.println("  " + p + " (" + size(p) + " B)");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
