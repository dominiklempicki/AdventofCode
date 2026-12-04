import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Day3 {

    private static boolean czyNalezy(List<char[]> grid, int r, int c) {
        return r >= 0 && r < grid.size() && c >= 0 && c < grid.get(r).length && grid.get(r)[c] == '#';
    }

    public static void main(String[] args) throws IOException {
        Scanner dane = new Scanner(new File("dane.in"));

        List<char[]> plansza = new ArrayList<>();
        while (dane.hasNextLine()) {
            String wiersz = dane.nextLine();
            if (!wiersz.isEmpty()) plansza.add(wiersz.toCharArray());
        }

        int h = plansza.size();
        int w = plansza.get(0).length;
        long suma = 0;

        for (int x = 0; x < h; x++) {
            for (int y = 0; y < w; y++) {
                if (plansza.get(x)[y] != '#') continue;

                for (int i = 1; i < h; i++) {
                    for (int j = 0; j < w; j++) {
                        int x2 = x + i, y2 = y + j;
                        if (!czyNalezy(plansza, x2, y2)) continue;

                        int x4 = x - j, c4 = y + i;
                        int x3 = x2 - j, c3 = y2 + i;

                        if (czyNalezy(plansza, x3, c3) && czyNalezy(plansza, x4, c4)) suma++;

                    }
                }
            }
        }

        System.out.println(suma);
    }
}