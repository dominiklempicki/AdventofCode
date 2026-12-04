import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class SolutionPart1 {
    public static void main(String[] args) throws IOException {
        Scanner dane = new Scanner(new File("dane.in"));

        int suma = 0;
        while (dane.hasNextLine()) {
            String wiersz = dane.nextLine().trim();
            if (wiersz.isEmpty()) continue;

            int n = wiersz.length();
            for (int k = 1; k <= n; k++) {
                char[] wzorzec = new char[k];   // '\0' = jeszcze nieznany
                boolean pasuje = true;

                for (int i = 0; i < n; i++) {
                    char c = wiersz.charAt(i);
                    if (c == '?') continue;

                    int r = i % k;
                    if (wzorzec[r] == '\0') {
                        wzorzec[r] = c;
                    } else if (wzorzec[r] != c) {
                        pasuje = false;
                        break;
                    }
                }

                if (pasuje) {
                    suma += k;
                    break;
                }
            }
        }
        System.out.println(suma);
    }
}