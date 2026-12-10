import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class SolutionPart1 {
    private static final List<List<char[]>> regiony = new ArrayList<>();
    private record Pozycja(int x, int y) {}

    public static long bfs(List<char[]> region, Pozycja start, Pozycja cel) {
        record Punkt(int x, int y, long odl) {}

        int rows = region.size();
        int cols = region.get(0).length;
        boolean[][] odwiedzone = new boolean[rows][cols];
        Queue<Punkt> kolejka = new ArrayDeque<>();

        kolejka.add(new Punkt(start.x(), start.y(), 0));
        odwiedzone[start.x()][start.y()] = true;

        int[][] kierunki = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        while (!kolejka.isEmpty()) {
            Punkt akt = kolejka.poll();
            if (akt.x() == cel.x() && akt.y() == cel.y()) return akt.odl();

            for (int[] d : kierunki) {
                int nx = akt.x() + d[0];
                int ny = akt.y() + d[1];

                if (nx >= 0 && nx < rows && ny >= 0 && ny < cols) {
                    if (!odwiedzone[nx][ny] && region.get(nx)[ny] != '#') {
                        odwiedzone[nx][ny] = true;
                        kolejka.add(new Punkt(nx, ny, akt.odl() + 1));
                    }
                }
            }
        }

        return -1;
    }


    private static long minSumaPrzypisania(long[][] koszt, int idxRobota, boolean[] zajeteBazy, long aktSuma) {
        int liczbaRobotow = koszt.length;
        if (idxRobota == liczbaRobotow) return aktSuma;

        long najlepsza = Long.MAX_VALUE;
        int liczbaBaz = koszt[0].length;

        for (int b = 0; b < liczbaBaz; b++) {
            if (!zajeteBazy[b]) {
                if(koszt[idxRobota][b] == -1) continue;
                zajeteBazy[b] = true;
                long kandydat = minSumaPrzypisania(koszt, idxRobota + 1, zajeteBazy, aktSuma + koszt[idxRobota][b]);
                if (kandydat < najlepsza) najlepsza = kandydat;
                zajeteBazy[b] = false;
            }
        }

        return najlepsza;
    }

    public static void main(String[] args) {
        List<String> linie;
        try {
            linie = Files.readAllLines(Path.of("dane.in"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        if (linie.isEmpty()) {
            System.out.println(0);
            return;
        }

        List<char[]> aktualnyRegion = new ArrayList<>();
        for (String linia : linie) {
            if (linia.trim().isEmpty()) {
                if (!aktualnyRegion.isEmpty()) {
                    regiony.add(aktualnyRegion);
                    aktualnyRegion = new ArrayList<>();
                }
            } else aktualnyRegion.add(linia.toCharArray());
        }
        if (!aktualnyRegion.isEmpty()) regiony.add(aktualnyRegion);

        long iloczynWynikow = 1;

        for (int r = 0; r < regiony.size(); r++) {
            List<char[]> plansza = regiony.get(r);
            List<Pozycja> roboty = new ArrayList<>();
            List<Pozycja> bazy = new ArrayList<>();

            for (int y = 0; y < plansza.size(); y++) {
                char[] wiersz = plansza.get(y);
                for (int x = 0; x < wiersz.length; x++) {
                    if (wiersz[x] == '@') roboty.add(new Pozycja(y, x));
                    else if (wiersz[x] == 'S') bazy.add(new Pozycja(y, x));
                }
            }

            long[][] macierzKosztow = new long[roboty.size()][bazy.size()];
            for (int i = 0; i < roboty.size(); i++) {
                for (int j = 0; j < bazy.size(); j++) macierzKosztow[i][j] = bfs(plansza, roboty.get(i), bazy.get(j));
            }

            long minDlaRegionu = minSumaPrzypisania(macierzKosztow, 0, new boolean[bazy.size()], 0);

            System.out.println("Region " + (r + 1) + ": " + minDlaRegionu);
            iloczynWynikow *= minDlaRegionu;
        }

        System.out.println("Wynik końcowy (iloczyn): " + iloczynWynikow);
    }
}