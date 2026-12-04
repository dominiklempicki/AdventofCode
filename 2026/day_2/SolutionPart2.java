import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class SolutionPart2 {
    public static void main(String[] args) throws IOException {
        Scanner dane = new Scanner(new File("dane.in"));
        final String kolory = "roygbv";
        long suma = 0;
        int pozycja = 0;
        while (dane.hasNextLine()) {
            String wiersz = dane.nextLine();
            int[] licznik = new int[kolory.length()];
            for (char i : wiersz.toCharArray()) ++licznik[kolory.indexOf(i)];

            for(int p = 0; p < wiersz.length(); p++) {
                int najlepsza_odl = 0;
                int najlepsze_i = 0;
                for (int i = 0; i < licznik.length; ++i) {
                    if (licznik[i] <= 0) continue;
                    int odleglosc = (i - pozycja + licznik.length) % licznik.length;
                    if (odleglosc == 0) odleglosc = licznik.length;
                    if (najlepsza_odl < odleglosc) {
                        najlepsza_odl = odleglosc;
                        najlepsze_i = i;
                    }
                }
                suma += najlepsza_odl;
                pozycja = najlepsze_i;
                --licznik[najlepsze_i];
            }
        }
        System.out.println(suma);
    }
}

