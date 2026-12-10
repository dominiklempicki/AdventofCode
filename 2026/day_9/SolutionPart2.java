import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SolutionPart2 {
    static private long aktualneN(long aktualna,long krok) {
        return aktualna + krok * (krok + 1) / 2;
    }
    static private long obliczKrok(long aktualna,long idx) {
        long lewy = 1;
        long prawy = 1;
        while (aktualneN(aktualna, prawy) <= idx) prawy <<= 1;
        while (lewy < prawy) {
            long srodek = lewy + (prawy - lewy) / 2;
            if(aktualneN(aktualna,srodek) > idx) prawy = srodek;
            else lewy = srodek + 1;
        }
        return lewy;
    }
    private static char znajdzZnak(String znaki,long idx) {
        while(idx >= znaki.length()) {
            long krok = obliczKrok(znaki.length(),idx);
            long poprzednia = aktualneN(znaki.length(),krok - 1);
            idx = 2 * krok - 2 - (idx - poprzednia);
        }

        return znaki.charAt((int)idx);
    }
    public static void main(String[] arg) {
        List<String> dane = pobierzDane("dane.in");
        if(dane == null || dane.isEmpty()) return;

        String seed = dane.get(0).split(" ")[1];
        long start = Long.parseLong(dane.get(1).split(" ")[2]);
        int dl = Integer.parseInt(dane.get(2).split(" ")[2]);
        StringBuilder ciog = new StringBuilder();
        start += 100000000000000L;

        for(int i = 0;i < dl;++i) ciog.append(znajdzZnak(seed,start-1+i));

        System.out.println(ciog.toString());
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