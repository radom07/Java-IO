package com.example.pliki.sam02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class Grep {

    // Globalne liczniki
    private static int lacznieDopasowan = 0;
    private static int laczniePlikow = 0;

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Błąd: Wymagane argumenty: <katalog_startowy> <szukana_fraza>");
            return;
        }

        Path katalogStartowy = Path.of(args[0]);
        String fraza = args[1];

        if (!Files.exists(katalogStartowy)) {
            System.out.println("Błąd: Katalog " + katalogStartowy + " nie istnieje.");
            return;
        }

        try (Stream<Path> drzewo = Files.walk(katalogStartowy)) {
            drzewo
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .forEach(path -> {
                        try {
                            przeszukajPlik(path, fraza);
                        } catch (IOException e) {
                            System.err.println("Błąd odczytu pliku " + path + ": " + e.getMessage());
                        }
                    });

            System.out.printf("Znaleziono %d dopasowań w %d plikach%n", lacznieDopasowan, laczniePlikow);

        } catch (IOException e) {
            System.err.println("Błąd podczas przeszukiwania katalogu: " + e.getMessage());
        }
    }

    private static void przeszukajPlik(Path plik, String fraza) throws IOException {
        List<String> linie = Files.readAllLines(plik);

        boolean czyZnaleziono = false;
        String frazaDoPorownania = fraza.toLowerCase();

        for (int i = 0; i < linie.size(); i++) {
            String aktualnaLinia = linie.get(i);
            if (aktualnaLinia.toLowerCase().contains(frazaDoPorownania)) {
                czyZnaleziono = true;
                System.out.println(plik + ":" + (i + 1) + ": " + aktualnaLinia);
                lacznieDopasowan++;
            }
        }

        if (czyZnaleziono) {
            laczniePlikow++;
        }
    }
}