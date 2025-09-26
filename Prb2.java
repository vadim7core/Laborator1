import java.util.Scanner;

public class Prb2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Citim numarul
        System.out.print("Introduceti numarul de 3 cifre : ");
        int n = scanner.nextInt();

        // Descompunem in cifre
        int sute = n / 100;
        int zeci = (n / 10) % 10;
        int unitati = n % 10;

        // Numaram cate impare
        int k = 0;
        if (sute % 2 != 0) k++;
        if (zeci % 2 != 0) k++;
        if (unitati % 2 != 0) k++;

        // Rezultatul
        System.out.println(k);
    }
}
