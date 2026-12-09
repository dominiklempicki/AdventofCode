import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class SolutionPart1 {

    public static void main(String[] args) {
        List<String> dane = pobierzDane("dane.in");
        HashMap<Integer,HashSet<Integer>> graf = new HashMap<>();
        for (String linia : dane) {
            String[] czesci = linia.split("-");

            int id = Integer.parseInt(czesci[0]);

            String[] sasiedzi = czesci[1].split(",");
            HashSet<Integer> poloczenia = new HashSet<>();
            graf.putIfAbsent(id, new HashSet<>());
            for (String s : sasiedzi) {
                int kolejnySasiad = Integer.parseInt(s);
                graf.putIfAbsent(kolejnySasiad, new HashSet<>());
                poloczenia.add(kolejnySasiad);
                graf.get(id).add(kolejnySasiad);
                graf.get(kolejnySasiad).add(id);
            }
        }

        int maks = Integer.MAX_VALUE;
        int ktorySrodek = 0;

        for (int id : graf.keySet()) {
            int wynik = bfs(id, graf);

            if (wynik < maks) {
                maks = wynik;
                ktorySrodek = id;
            }
        }

        System.out.println(ktorySrodek);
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

    private static int bfs(int start,HashMap<Integer,HashSet<Integer>> graf) {
        int maks = 0;
        class wierzcholek {
            int id;
            int odl;
            wierzcholek(int id, int odl) {
                this.id = id;
                this.odl = odl;
            }
        }
        Queue<wierzcholek> doPrzetworzenia = new LinkedList<>();
        doPrzetworzenia.add(new wierzcholek(start,0));
        HashSet<Integer> odwiedzone = new HashSet<>();
        odwiedzone.add(start);
        while (!doPrzetworzenia.isEmpty()) {
            wierzcholek aktualny = doPrzetworzenia.poll();
            int odl = aktualny.odl;
            if(odl > maks) maks = odl;
            for(int i : graf.get(aktualny.id)) {
                if(odwiedzone.add(i)) {doPrzetworzenia.add(new wierzcholek(i,odl + 1));}
            }
        }
        return maks;
    }

}