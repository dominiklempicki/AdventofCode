import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class SolutionPart2 {
    public static void main(String[] args) throws IOException {
        Scanner dane = new Scanner(new File("dane.in"));

        StringBuilder sb = new StringBuilder();
        while (dane.hasNextLine()) sb.append( dane.nextLine());

        String kod = sb.toString();
        int n = kod.length();
        char[] wzorzec = new char[n];
        for (int i = 1; i <= n; i++) {
            Arrays.fill(wzorzec, 0,i,'\0');
            boolean dobry = true;
            for (int j = 0; j < n; j++) {
                char c = kod.charAt(j);
                if(c == '?') continue;
                int r = j % i;
                if (wzorzec[r] == '\0') wzorzec[r] = c;
                else if(wzorzec[r] != c) {
                    dobry = false;
                    break;
                }
            }
            if (dobry) {
                System.out.println(i);
                break;
            }
        }
        //int suma = 0;

        //System.out.println(suma);
    }
}
