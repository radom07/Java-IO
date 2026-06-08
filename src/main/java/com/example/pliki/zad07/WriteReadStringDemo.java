package com.example.pliki.zad07;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class WriteReadStringDemo {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("dane"));
        Path plik = Path.of("dane/wiersz.txt");

        // === ZAPIS — jedna linia kodu ===
        String tresc = """
                Litwo, Ojczyzno moja! ty jesteś jak zdrowie;
                Ile cię trzeba cenić, ten tylko się dowie,
                Kto cię stracił.
                """;

        Files.writeString(plik, tresc);
        System.out.println("Zapisano " + tresc.length() + " znaków.");

        // === ODCZYT — też jedna linia ===
        String wczytane = Files.readString(plik);
        System.out.println("\n--- Wczytane z pliku ---");
        System.out.println(wczytane);

        // === DOPISYWANIE (z opcją APPEND) ===
        Files.writeString(plik,
                "\n— Adam Mickiewicz, Pan Tadeusz\n",
                StandardOpenOption.APPEND);

        System.out.println("Po dopisaniu autora:\n");
        System.out.println(Files.readString(plik));
//        System.out.println(Files.readString(Path.of("dane/nieistnieje.txt"))); // NoSuchFileException
        Files.writeString(Path.of("dane/config.json"), "{\"port\": 8080, \"debug\": true}");
    }
}
