import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class SolutionPart2 {

    public static void main(String[] args) {
        List<String> dane = pobierzDane("dane.in");

        List<String[]> instrukcje = new ArrayList<>();
        HashMap<String, Integer> indeks = new HashMap<>();

        for (String s : dane) {
            if (s.isBlank()) continue;
            String[] t = s.trim().split(" ");
            instrukcje.add(t);
            indeks.putIfAbsent(t[0], indeks.size());
            for (String i : t) {
                if (i.equals("between")) {
                    indeks.putIfAbsent(t[t.length - 3], indeks.size());
                    indeks.putIfAbsent(t[t.length - 1], indeks.size());
                } else if (i.equals("from")) indeks.putIfAbsent(t[t.length - 1], indeks.size());
            }
        }

        int liczbaPunktow = indeks.size();
        int liczbaRownan = instrukcje.size();


        double[][] macierz = new double[liczbaRownan][liczbaPunktow + 2];

        for (int r = 0; r < liczbaRownan; r++) {
            String[] t = instrukcje.get(r);
            int id_1 = indeks.get(t[0]);
            for (String i : t) {
                if (i.equals("at")) {
                    String[] wspolrzedne = t[3].split(",");
                    macierz[r][id_1] = 1;
                    macierz[r][liczbaPunktow] = Integer.parseInt(wspolrzedne[0]);
                    macierz[r][liczbaPunktow + 1] = Integer.parseInt(wspolrzedne[1]);
                } else if (i.equals("from")) {
                    int id_2 = indeks.get(t[t.length - 1]);
                    String[] wspolrzedne = t[2].split(",");
                    macierz[r][id_1] += 1;
                    macierz[r][id_2] -= 1;
                    macierz[r][liczbaPunktow] = Integer.parseInt(wspolrzedne[0]);
                    macierz[r][liczbaPunktow + 1] = Integer.parseInt(wspolrzedne[1]);
                } else if (i.equals("between")) {
                    int id_2 = indeks.get(t[t.length - 3]);
                    int id_3 = indeks.get(t[t.length - 1]);
                    macierz[r][id_1] += 2;
                    macierz[r][id_2] -= 1;
                    macierz[r][id_3] -= 1;
                }
            }
        }

        double eps = 1e-9;
        int[] wierszGlowny = new int[liczbaPunktow];
        Arrays.fill(wierszGlowny, -1);
        int wiersz = 0;

        for (int kolumna = 0; kolumna < liczbaPunktow && wiersz < liczbaRownan; kolumna++) {
            int najlepszy = wiersz;
            for (int r = wiersz + 1; r < liczbaRownan; r++) {
                if (Math.abs(macierz[r][kolumna]) > Math.abs(macierz[najlepszy][kolumna])) najlepszy = r;
            }
            if (Math.abs(macierz[najlepszy][kolumna]) < eps) continue;

            double[] pomocniczy = macierz[wiersz];
            macierz[wiersz] = macierz[najlepszy];
            macierz[najlepszy] = pomocniczy;

            double dzielnik = macierz[wiersz][kolumna];
            for (int j = 0; j < liczbaPunktow + 2; j++) macierz[wiersz][j] /= dzielnik;

            for (int r = 0; r < liczbaRownan; r++) {
                if (r == wiersz) continue;
                double wspolczynnik = macierz[r][kolumna];
                if (Math.abs(wspolczynnik) < eps) continue;
                for (int j = 0; j < liczbaPunktow + 2; j++) macierz[r][j] -= wspolczynnik * macierz[wiersz][j];
            }
            wierszGlowny[kolumna] = wiersz++;
        }


        int idX = indeks.get("X");
        int wierszX = wierszGlowny[idX];
        boolean wyznaczony = wierszX >= 0;
        if (wyznaczony) {
            for (int j = 0; j < liczbaPunktow; j++) {
                if (j != idX && Math.abs(macierz[wierszX][j]) > eps) wyznaczony = false;
            }
        }

        if (wyznaczony) System.out.println("X: " + Math.round(macierz[wierszX][liczbaPunktow]) + "," + Math.round(macierz[wierszX][liczbaPunktow + 1]));
        else System.out.println("Nie udało się");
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