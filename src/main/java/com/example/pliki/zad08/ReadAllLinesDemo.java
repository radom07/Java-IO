package com.example.pliki.zad08;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class ReadAllLinesDemo {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("dane"));
        Path plik = Path.of("dane/zadania.txt");

        // === ZAPIS LISTY DO PLIKU ===
        List<String> zadania = List.of(
                "[ ] Kupić chleb",
                "[ ] Wynieść śmieci",
                "[x] Odpisać na maila",
                "[ ] Zadzwonić do mamy",
                "[x] Zapłacić rachunek za prąd"
        );
        Files.write(plik, zadania);
        System.out.println("Zapisano " + zadania.size() + " zadań do " + plik);

        // === ODCZYT WSZYSTKICH LINII ===
        List<String> wczytane = Files.readAllLines(plik);
        System.out.println("\nWczytane zadania:");
        for (int i = 0; i < wczytane.size(); i++) {
            System.out.println((i + 1) + ". " + wczytane.get(i));
        }

        // === FILTROWANIE — tylko nieukończone ===
        System.out.println("\nNieukończone:");
        for (String z : wczytane) {
            if (z.startsWith("[ ]")) {
                System.out.println("  -> " + z);
            }
        }
        // === FILTROWANIE — Ukończono X z Y zadań ===
        int wykonane = 0;
        for (String z : wczytane) {
            if (z.startsWith("[x]")) {
                wykonane++;
            }
        }
        System.out.println("\nUkończono " + wykonane + " z " + wczytane.size() + " zadań");

        // === MODYFIKACJA — dodajemy nowe zadanie i zapisujemy ===
        List<String> noweZadania = new ArrayList<>(wczytane);
//        zadania.add("[ ] Wyrzucić śmieci od sąsiada"); // to jest List.of - immutable
//        wczytane.add("[ ] Wyrzucić śmieci od sąsiada"); // to jest z readAllLines które zwraca normalną listę i jest ok
        noweZadania.add("[ ] Wyrzucić śmieci od sąsiada");
        Files.write(plik, noweZadania, StandardOpenOption.APPEND);
        System.out.println("\nZapisano nową wersję, teraz " + noweZadania.size() + " zadań.");
    }
}
