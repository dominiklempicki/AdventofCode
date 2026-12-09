import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.HashMap;

public class SolutionPart1 {

    public static void main(String[] args) {
        List<String> dane = pobierzDane("dane.in");
        String seed = dane.get(0).trim().split("\\s+")[1];
        int start = Integer.parseInt(dane.get(1).trim().split("\\s+")[2]);
        int dlugossc = Integer.parseInt(dane.get(2).trim().split("\\s+")[2]);
        StringBuilder s = new StringBuilder(seed);

        for (int i = 1; s.length() < start + dlugossc - 1; i++) {
            StringBuilder kawalek = new StringBuilder(s.substring(i-1,2 * i - 1));
            s.append(kawalek.reverse());
        }
        System.out.println(s.substring(start - 1, start + dlugossc - 1).toString());
        }


    private static List<String> pobierzDane(String nazwaPliku) {
        List<String> dane = null;
        try {
            dane = Files.readAllLines(Path.of(nazwaPliku));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return dane;
    }


}



import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SolutionPart2 {

    private static final long PRZESUNIECIE = 100_000_000_000_000L;

    public static void main(String[] args) throws IOException {

        List<String> dane = Files.readAllLines(Path.of("dane.in"));

        String seed = dane.get(0).split(":")[1].trim();

        long start = Long.parseLong(dane.get(1).trim().split("\\s+")[2]) + PRZESUNIECIE;
        int dlugosc = Integer.parseInt(dane.get(2).trim().split("\\s+")[2]);

        StringBuilder wynik = new StringBuilder();

        for (int i = 0; i < dlugosc; i++) wynik.append(znakNaPozycji(start - 1 + i, seed));

        System.out.println(wynik);
    }

    private static char znakNaPozycji(long p,final String seed) {

        while (p >= seed.length()) {

            long a = 1;
            long b = 1;

            while (dlugoscPoKroku(b,seed.length()) <= p) b *= 2;

            while (a < b) {
                long srodek = a + (b - a) / 2;

                if (dlugoscPoKroku(srodek, seed.length()) > p) b = srodek;
                else a = srodek + 1;
            }

            long n = a;
            long poprzedniaDlugosc = seed.length() + n * (n - 1) / 2;

            p = 2 * n - 2 - (p - poprzedniaDlugosc);
        }

        return seed.charAt((int) p);
    }

    private static long dlugoscPoKroku(final long n,final int dl) {
        return dl + n * (n + 1) / 2;
    }
}
