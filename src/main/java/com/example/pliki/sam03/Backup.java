package com.example.pliki.sam03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Backup {

    private static final Path PLIK_ZRODLOWY = Path.of("dane/sam03/wazne.txt");
    private static final Path KATALOG_BACKUPOW = Path.of("dane/sam03/backupy");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    public static void main(String[] args) {
        if (!Files.exists(PLIK_ZRODLOWY)) {
            System.out.println("Plik źrodłowy: " + PLIK_ZRODLOWY.getFileName() + " nie istnieje.");
            return;
        }
        try {
            Files.createDirectories(KATALOG_BACKUPOW);
            String timestamp = LocalDateTime.now().format(FORMATTER);
            String nowaNazwa = "wazne_" + timestamp + ".txt";

            Path plikDocelowy = KATALOG_BACKUPOW.resolve(nowaNazwa);

            Files.copy(PLIK_ZRODLOWY, plikDocelowy);

            System.out.println("Utworzono backup: " + plikDocelowy.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Błąd systemowy podczas tworzenia backupu: " + e.getMessage());
        }
    }
}