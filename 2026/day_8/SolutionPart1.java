import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SolutionPart1 {
    public static void main(String[] arg) {
        List<String> dane = pobierzDane("dane.in");
        if(dane == null || dane.isEmpty()) return;

        String seed = dane.get(0).split(" ")[1];
        int start = Integer.parseInt(dane.get(1).split(" ")[2]);
        int dl = Integer.parseInt(dane.get(2).split(" ")[2]);
        StringBuilder ciog = new StringBuilder(seed);
        for(int i = 1;ciog.length() <= start + dl;++i) {
            StringBuilder wycinek = new StringBuilder(ciog.substring(i-1,2 * i - 1));
            ciog.append(wycinek.reverse());
        }
        System.out.println(ciog.substring(start - 1, start + dl - 1));
    }
    private static List<String> pobierzDane(String nazwaPliku) {
        try {
            return Files.readAllLines(Path.of(nazwaPliku));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}