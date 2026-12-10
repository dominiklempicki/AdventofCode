import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.HashMap;

public class SolutionPart1 {
    enum Kierunek {
        GORA(-1, 0),
        DOL(1, 0),
        LEWO(0, -1),
        PRAWO(0, 1);

        final int dx;
        final int dy;

        Kierunek(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }
        Kierunek przeciwny() {
            return switch(this) {
                case GORA -> DOL;
                case DOL -> GORA;
                case LEWO -> PRAWO;
                case PRAWO -> LEWO;
            };
        }
    }
    public static boolean czyPolaczone(char znak, Kierunek kierunek) {
        return switch (znak) {
            case '|' -> kierunek == Kierunek.GORA || kierunek == Kierunek.DOL;
            case '-' -> kierunek == Kierunek.LEWO || kierunek == Kierunek.PRAWO;
            case 'F' -> kierunek == Kierunek.DOL || kierunek == Kierunek.PRAWO;
            case '7' -> kierunek == Kierunek.DOL || kierunek == Kierunek.LEWO;
            case 'L' -> kierunek == Kierunek.GORA || kierunek == Kierunek.PRAWO;
            case 'J' -> kierunek == Kierunek.GORA || kierunek == Kierunek.LEWO;
            default -> false;
        };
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
    private static final char[] KSZTALTY = {'|', '-', 'F', '7', 'L', 'J'};
    public static Set<Character> mozliweKsztalty(char lewySasiad) {

        Set<Character> wynik = new HashSet<>();

        for (char ksztalt : KSZTALTY) {

            if (!czyPolaczone(lewySasiad, Kierunek.PRAWO)
                    || czyPolaczone(ksztalt, Kierunek.LEWO)) {

                wynik.add(ksztalt);
            }
        }

        return wynik;
    }


    public static Set<Character> mozliweKsztalty(List<String> graf, int x, int y) {
        Set<Character> wynik = new HashSet<>();
        for (char ksztalt : new char[]{'|', '-', 'F', '7', 'L', 'J'}) {

            /*if (!czyPolaczone(lewySasiad, Kierunek.PRAWO) || czyPolaczone(ksztalt, Kierunek.LEWO)) {
                wynik.add(ksztalt);
            }*/
        }
        return wynik;
    }

    public static void dfs(List<String> graf, int x, int y,
                           boolean[][] odwiedzone) {

        if (x < 0 || y < 0 || x >= graf.size() || y >= graf.get(x).length()) return;

        if (odwiedzone[x][y]) return;

        char znak = graf.get(x).charAt(y);

        if (znak == '#') return;

        odwiedzone[x][y] = true;

        for (Kierunek k : Kierunek.values()) {
            if (czyPolaczone(znak, k)) {
                dfs(graf, x + k.dx, y + k.dy, odwiedzone);
            }
        }
    }

    public static long czasBazowy(char znak) {
        return switch (znak) {
            case '|' -> 2L;
            case '-' -> 3L;
            case 'F' -> 5L;
            case '7' -> 7L;
            case 'L' -> 11L;
            case 'J' -> 13L;
            default -> 0L;
        };
    }

    private static boolean czyPasujeDoOtoczenia(char[][] plansza,int x,int y,char kandydat) {
        for(Kierunek k : Kierunek.values()) {
            boolean pasuje = czyPolaczone(kandydat,k);
            int dx = x + k.dx;
            int dy = y + k.dy;
            if(dx < 0 || dy < 0 || dx >= plansza.length || dy >= plansza[0].length) {
                if(pasuje) return false;
                continue;
            }
            char sasiad = plansza[dx][dy];
            if(sasiad == '#') {
                if(pasuje) return false;
                continue;
            }
            if(sasiad != '.') {
                boolean sasiadPoloczony = czyPolaczone(sasiad,k.przeciwny());
                if(pasuje != sasiadPoloczony) return false;
            }
        }
        return true;
    }


    public static void rozwiozPlansze(char[][] plansza) {
        boolean zmiana = false;
        do {
            zmiana = false;
            for(int i = 0; i < plansza.length; i++) {
                for(int j = 0; j < plansza[0].length; j++) {
                    if(plansza[i][j] == '.') {
                        char pasujocy = '\0';
                        int liczbaPasujocych = 0;
                        for(char kszalt : KSZTALTY) {
                            if(czyPasujeDoOtoczenia(plansza,i,j,kszalt)) {
                                ++liczbaPasujocych;
                                pasujocy = kszalt;
                            }
                        }
                        if(liczbaPasujocych == 1) {
                            plansza[i][j] = pasujocy;
                            zmiana = true;
                        }
                    }
                }
            }
        } while (zmiana);
    }

    public static long czasDrukowania(char[][] plansza) {
        long suma = 0;
        for(int x = 0; x < plansza.length; x++) {
            for(int y = 0; y < plansza[0].length; y++) {
                long baza = czasBazowy(plansza[x][y]);
                if(baza > 0){
                    long polozenie = 1L + x + 1000 * y;
                    suma += baza * polozenie;
                }
            }
        }
        return suma;
    }

    public static void main(String[] args) {
        List<String> dane = pobierzDane("dane.in");
        char[][] plansza = new char[dane.size()][dane.get(0).length()];
        for(int x = 0; x < plansza.length; x++) plansza[x] = dane.get(x).toCharArray();
        rozwiozPlansze(plansza);
        for(char[] wiersz : plansza) System.out.println(wiersz);
        System.out.println(czasDrukowania(plansza));
    }

}