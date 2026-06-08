package com.example.pliki.zad12;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class BinaryStreamsDemo {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("dane"));

        // === 1. Stwórzmy "sztuczny" plik binarny — sekwencję 256 bajtów ===
        Path zrodlo = Path.of("dane/binarny.dat");
        byte[] zawartosc = new byte[256];
        for (int i = 0; i < 256; i++) {
            zawartosc[i] = (byte) i;
        }
        Files.write(zrodlo, zawartosc);
        System.out.println("Stworzono " + zrodlo + " (" + Files.size(zrodlo) + " B)");

        // === 2. Skopiowanie strumieniowo (klasyczny patent) ===
        Path cel = Path.of("dane/binarny_kopia.dat");
//        try (InputStream in = new BufferedInputStream(Files.newInputStream(Path.of("dane/foto.png")));
        try (InputStream in = new BufferedInputStream(Files.newInputStream(zrodlo));
             OutputStream out = new BufferedOutputStream(Files.newOutputStream(cel))) {

//            byte[] bufor = new byte[1];   // czytamy po 1 bajcie, działa ale wolno
//            byte[] bufor = new byte[8192];   // czytamy po 8192 bajty, typowy rozmiar bufora
            byte[] bufor = new byte[64];   // czytamy po 64 bajty
            int przeczytanych;
            in.transferTo(out); //jednolinijkowiec: To standardowy sposób od Javy 9 — krócej, szybciej.
//            while ((przeczytanych = in.read(bufor)) != -1) {   // -1 = koniec pliku
//                out.write(bufor, 0, przeczytanych);
//            }
        }
        System.out.println("Skopiowano strumieniowo do " + cel
                + " (" + Files.size(cel) + " B)");

        // === 3. Skrót dla małych plików: readAllBytes / write ===
        Path celSkrot = Path.of("dane/binarny_skrot.dat");
        byte[] wszystkie = Files.readAllBytes(zrodlo);
        Files.write(celSkrot, wszystkie);
        System.out.println("Skopiowano przez readAllBytes/write: "
                + celSkrot + " (" + Files.size(celSkrot) + " B)");

        // === 4. Skrót II: Files.copy(InputStream, Path) ===
        Path celCopy = Path.of("dane/binarny_copy.dat");
        try (InputStream in = Files.newInputStream(zrodlo)) {
            Files.copy(in, celCopy, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
        System.out.println("Skopiowano przez Files.copy: "
                + celCopy + " (" + Files.size(celCopy) + " B)");

//        String s = Files.readString(Path.of("dane/binarny.dat")); //MalformedInputException
//        System.out.println(s);
    }
}
