import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class SolutionPart1 {
    public static void main() throws IOException {
        List<String> dane = pobierzDane("dane.in");
        Map<Integer,Integer> liczby = new HashMap<>();

        for(String line : dane) {
            line = line.trim();
            if(line.length() == 0) continue;
            int liczba = Integer.parseInt(line);
            liczby.merge(liczba, 1, Integer::sum);
            //System.out.println(line);
        }
        List<Map.Entry<Integer,Integer>> wynik = liczby.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(3).toList();

        System.out.println(wynik.get(0).getKey() * wynik.get(1).getKey() * wynik.get(2).getKey());
    }
    private static List<String> pobierzDane(String nazwaPliku) throws IOException {
        List<String> dane = Files.readAllLines(Path.of(nazwaPliku));
        return dane;
    }
}