package com.example.pliki.zad05;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathDemo {

    public static void main(String[] args) {
        // Dwa równoważne sposoby tworzenia Path
        Path p1 = Path.of("dane", "raporty", "2024", "styczen.csv");
        Path p2 = Paths.get("dane/raporty/2024/styczen.csv");
        Path scieżka = Path.of("a", "b", "c.txt");

        Path baza2 = Path.of("/Users/anna/projekt");
        Path plik = Path.of("/Users/anna/projekt/dane/raport.txt");
        Path baza2AndPlik = baza2.relativize(plik);

        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);
        System.out.println("Czy te same? " + p1.equals(p2));

        System.out.println("\n--- analiza ścieżki p1 ---");
        System.out.println("getFileName():   " + p1.getFileName());     // styczen.csv
        System.out.println("getParent():     " + p1.getParent());       // dane/raporty/2024
        System.out.println("getRoot():       " + p1.getRoot());         // null (relative)
        System.out.println("getNameCount():  " + p1.getNameCount());    // 4
        System.out.println("toAbsolutePath():" + p1.toAbsolutePath());  // /Users/.../dane/raporty/2024/styczen.csv

        // Iteracja po segmentach
        System.out.println("\n--- segmenty ---");
        for (int i = 0; i < p1.getNameCount(); i++) {
            System.out.println("  [" + i + "] " + p1.getName(i));
        }

        // Łączenie i normalizacja
        Path baza = Path.of("dane");
        Path dolaczone = baza.resolve("kopia/notatka.txt");
        System.out.println("\nresolve: " + dolaczone);

        Path brzydka = Path.of("dane/raporty/../raporty/./2024/styczen.csv");
        System.out.println("brzydka:    " + brzydka);
        System.out.println("normalize: " + brzydka.normalize());

        // Konwersja do starego File (jeśli musisz użyć starego API)
        java.io.File staryFile = p1.toFile();
        System.out.println("\nJako File: " + staryFile.getAbsolutePath());

        System.out.println("subpath(0, 2): " + scieżka.subpath(0, 2));
        System.out.println("baza2AndPlik = " + baza2AndPlik);
    }
}
