import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.HashMap;

public class SolutionPart1 {

    public static void main(String[] args) {
        List<String> dane = pobierzDane("dane.in");
        class w {
            int x,y;
            boolean czyPomiedzy;
            w(int x, int y) {this.x = x; this.y = y;}
            w(int x, int y, boolean czyPomiedzy) {this.x = x; this.y = y;this.czyPomiedzy = czyPomiedzy;}
        }
        HashMap<String,w> wsp = new HashMap<>();
        List<w> niePrzetworzonePrzesuniecie = new ArrayList<>();
        class punkt {
            String a,b,c;
            punkt(String a, String b, String c) {this.a = a; this.b = b; this.c = c;}
        }
        List<punkt> niePrzetworzonePommiedzy = new ArrayList<>();

        for(String s : dane){
            String[] t = s.split(" ");
            String a =  t[0];
            for(String i : t){
                if(i.equals("at")) {
                    String[] wspolrzedne =  t[3].split(",");
                    int x = Integer.parseInt(wspolrzedne[0]);
                    int y = Integer.parseInt(wspolrzedne[1]);
                    wsp.put(a,new w(x,y));
                }
                else if(i.equals("from")) {
                    String id_1 = t[0];
                    String id_2 = t[t.length-1];
                    String[] wspolrzedne =  t[2].split(",");
                    int x = Integer.parseInt(wspolrzedne[0]);
                    int y = Integer.parseInt(wspolrzedne[1]);
                    if(wsp.containsKey(id_1)) {
                        w ak = wsp.get(id_1);
                        w nowe = new w(ak.x + x,ak.y + y);
                        wsp.put(id_2,nowe);
                    } else {
                        niePrzetworzonePrzesuniecie.add(new w(x,y,false));
                    }
                }
                else if(i.equals("between")) {
                    String id_1 = t[0];
                    String id_2 = t[t.length-3];
                    String id_3 = t[t.length-1];
                    if(wsp.containsKey(id_2) && wsp.containsKey(id_3)) {
                        w aw = wsp.get(id_2);
                        w bw = wsp.get(id_3);
                        int nowy_x = (aw.x + bw.x) / 2;
                        int nowy_y = (aw.y + bw.y) / 2;
                        wsp.put(id_1,new w(nowy_x,nowy_y));
                    } else {
                        niePrzetworzonePommiedzy.add(new punkt(id_1,id_2,id_3));
                    }
                }
            }

        }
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


}

