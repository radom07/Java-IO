package com.example.pliki.zad11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class CopyMoveDemo {

    public static void main(String[] args) throws IOException {
        Path dane = Path.of("dane");
        Files.createDirectories(dane);

        Path zrodlo = dane.resolve("oryginal.txt");
        Files.writeString(zrodlo, "To jest oryginalna treść.\nLinia druga.");
        System.out.println("Stworzono: " + zrodlo);

        // === KOPIOWANIE ===
        Path kopia = dane.resolve("kopia.txt");
        Files.deleteIfExists(kopia);  // posprzątaj na wszelki wypadek
        Files.copy(zrodlo, kopia);
        System.out.println("Skopiowano do: " + kopia);
        System.out.println("Treść kopii:\n" + Files.readString(kopia));

        // === Próba kopii, gdy cel istnieje — wybuchnie FileAlreadyExistsException ===
        try {
            Files.copy(zrodlo, kopia);   // już istnieje!
        } catch (IOException e) {
            System.out.println("\nWyjątek przy ponownym kopiowaniu: " + e.getClass().getSimpleName());
        }

        // === Kopia z nadpisywaniem ===
        Files.copy(zrodlo, kopia, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);
        System.out.println("Nadpisano kopię.");

        // === PRZENIESIENIE / RENAME ===
        Path nowaNazwa = dane.resolve("kopia_ze_zmienioną_nazwą.txt");
        Files.deleteIfExists(nowaNazwa);
        Files.move(kopia, nowaNazwa);
//        Files.move(dane.resolve("nie_istnieje.txt"), dane.resolve("nie_istnieje.txt")); // NoSuchFileException
        Files.copy(Path.of("dane"), Path.of("dane_kopia"));
        System.out.println("\nPrzeniesiono kopia.txt → " + nowaNazwa.getFileName());
        System.out.println("Czy stara kopia istnieje? " + Files.exists(kopia));
        System.out.println("Czy nowa nazwa istnieje? " + Files.exists(nowaNazwa));
    }
}
