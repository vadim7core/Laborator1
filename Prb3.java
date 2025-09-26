import java.util.Scanner;

public class Prb3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Citim cate numere
        System.out.print("Introduceti numarul note : ");
        int n = scanner.nextInt();

        int p = 1;

        // Citim notele de la tastatura
        System.out.print("Introduceti notele : ");
        for  (int i = 0; i < n; i++) {
            int a = scanner.nextInt();
            p *= a;
        }

        double media = Math.pow(p,(1.00/n)) ;

        // Afisam rezultatul
        System.out.print("Media geometrica a notelor este : ");
        System.out.printf("%.2f",media);
    }
}
