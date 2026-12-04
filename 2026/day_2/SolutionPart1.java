import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class SolutionPart1 {
    public static void main(String[] args) throws IOException {
        Scanner dane = new Scanner(new File("dane.in"));
        final String kolory = "roygbv";
        long suma = 0;
        int pozycja = 0;
        while (dane.hasNextLine()) {
            String wiersz = dane.nextLine();
            for(char i : wiersz.toCharArray()) {
                int szukana = kolory.indexOf(i);
                int odleglosc = (szukana - pozycja + kolory.length()) % kolory.length();
                if(odleglosc == 0) odleglosc = kolory.length();
                suma += odleglosc;
                pozycja = szukana;
            }
        }
        System.out.println(suma);
    }
}