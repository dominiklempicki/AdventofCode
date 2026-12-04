import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SolutionPart1 {
    public static void main(String[] args) throws IOException {
        Scanner dane = new Scanner(new File("dane.in"));

        List<char[]> plansza = new ArrayList<>();

        while (dane.hasNextLine()) {
            String wiersz = dane.nextLine();
            plansza.add(wiersz.toCharArray());
        }

        int suma = 0;

        for (int r = 0; r < plansza.size(); r++) {
            for (int c = 0; c < plansza.get(r).length; c++) {

                if (plansza.get(r)[c] != '#') continue;
                
                for (int odl = 1; r + odl < plansza.size() && c + odl < plansza.get(r).length; odl++) {
                    if (plansza.get(r)[c + odl] == '#' && plansza.get(r + odl)[c] == '#' && plansza.get(r + odl)[c + odl] == '#') suma++;
                }
            }
        }

        System.out.println(suma);
    }
}