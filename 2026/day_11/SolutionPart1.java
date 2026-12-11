import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.HashMap;

public class SolutionPart1 {
    public static long sumator(final String[] dane,long acc) {
        if(dane[2].equals("acc")) {
            if(dane[3].equals("+")) return acc + Long.parseLong(dane[4]);
            else return acc - Long.parseLong(dane[4]);
        } else {
            if(dane[3].equals("+")) return acc + Long.parseLong(dane[2]);
            else return Long.parseLong(dane[2]) - acc;
        }
    }
    public static void main(String[] args) {
        List<String> dane = new ArrayList<>();
        try {
            Scanner sc = new Scanner(new File("dane.in"));
            while(sc.hasNextLine()) dane.add(sc.nextLine());
            sc.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        long acc = 2026;
        for(String i : dane){
            String[] p = i.split("\\s+");
            if(i.contains("if")) {
                long liczba = Long.parseLong(p[p.length-1]);
                if(i.contains("<")) {
                    if(acc < liczba) acc = sumator(p,acc);
                } else if(i.contains(">")) {
                    if(acc > liczba) acc = sumator(p,acc);
                } else if(i.contains("=")) {
                    if(acc == liczba) acc = sumator(p,acc);
                }
            } else acc = sumator(p,acc);
        }
        System.out.println(acc);
    }

}
