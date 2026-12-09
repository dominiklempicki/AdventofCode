import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class SolutionPart2 {

    public static void main(String[] args) {
        List<String> dane = pobierzDane("dane.in");
        HashMap<Integer, HashSet<Integer>> graf = new HashMap<>();
        for (String linia : dane) {
            if (linia.isBlank()) continue;
            String[] czesci = linia.trim().split("-");
            int id = Integer.parseInt(czesci[0]);
            graf.putIfAbsent(id, new HashSet<>());
            for (String s : czesci[1].split(",")) {
                int sasiad = Integer.parseInt(s.trim());
                graf.putIfAbsent(sasiad, new HashSet<>());
                graf.get(id).add(sasiad);
                graf.get(sasiad).add(id);
            }
        }

        List<Integer> rogi = new ArrayList<>();
        for (var e : graf.entrySet())
            if (e.getValue().size() == 2) rogi.add(e.getKey());


        int A = rogi.get(0);
        HashMap<Integer, Integer> odA = bfs(A, graf);
        int B = rogi.get(1);
        if (odA.get(B) == Collections.max(odA.values())) B = rogi.get(2);
        HashMap<Integer, Integer> odB = bfs(B, graf);
        int w = odA.get(B); 

        HashMap<Integer, int[]> wsp = new HashMap<>();
        for (int id : graf.keySet()) {
            int y = (odA.get(id) + odB.get(id) - w) / 2;
            int x = odA.get(id) - y;
            wsp.put(id, new int[]{x, y});
        }

 
        int[][] cel = {{}, {47, 30}, {29, 59}, {56, 35}};

  
        for (int zamiana = 0; zamiana < 2; zamiana++) {
            for (int sx = -1; sx <= 1; sx += 2) {
                for (int sy = -1; sy <= 1; sy += 2) {
                    int[] p1 = przeksztalc(wsp.get(1), zamiana, sx, sy);
                    int tx = cel[1][0] - p1[0];
                    int ty = cel[1][1] - p1[1];

                    int[] p2 = przeksztalc(wsp.get(2), zamiana, sx, sy);
                    int[] p3 = przeksztalc(wsp.get(3), zamiana, sx, sy);

                    if (p2[0] + tx == cel[2][0] && p2[1] + ty == cel[2][1]
                            && p3[0] + tx == cel[3][0] && p3[1] + ty == cel[3][1]) {
                        int[] p = przeksztalc(wsp.get(2026), zamiana, sx, sy);
                        System.out.println((p[0] + tx) + "," + (p[1] + ty));
                    }
                }
            }
        }
    }

    private static int[] przeksztalc(int[] p, int zamiana, int sx, int sy) {
        int x = zamiana == 1 ? p[1] : p[0];
        int y = zamiana == 1 ? p[0] : p[1];
        return new int[]{sx * x, sy * y};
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

    private static HashMap<Integer, Integer> bfs(int start, HashMap<Integer, HashSet<Integer>> graf) {
        HashMap<Integer, Integer> odleglosci = new HashMap<>();
        Queue<Integer> kolejka = new LinkedList<>();
        odleglosci.put(start, 0);
        kolejka.add(start);
        while (!kolejka.isEmpty()) {
            int u = kolejka.poll();
            for (int v : graf.get(u)) {
                if (!odleglosci.containsKey(v)) {
                    odleglosci.put(v, odleglosci.get(u) + 1);
                    kolejka.add(v);
                }
            }
        }
        return odleglosci;
    }
}