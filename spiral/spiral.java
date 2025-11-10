import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] massive = new int[n][n];
        int levo = 0;
        int pravo = n - 1;
        int verh = 0;
        int niz = n - 1;
        int j = 1;

        while (levo <= pravo && verh <= niz) {
            for (int i = levo; i <= pravo; i++) {massive[verh][i] = j++;} verh++;
            for (int i = verh; i <= niz; i++) {massive[i][pravo] = j++;} pravo--;
            if (verh <= niz) {
                for (int i = pravo; i >= levo; i--) {massive[niz][i] = j++;} niz--;}
            if (levo <= pravo) {
                for (int i = niz; i >= verh; i--) {massive[i][levo] = j++;} levo++;}
        }

        for (int y = 0; y < n; y ++) {
            for (int x = 0; x < n; x++) {
                System.out.print(massive[y][x] + "\t");
            }
            System.out.println();
        }
    }
}
