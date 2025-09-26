import java.util.Scanner;

public class Prb1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Citim dimensiunea vectorului
        System.out.print("Introduceti numarul de elemente : ");
        int n = scanner.nextInt();
        int[] v = new int[n + 1];

        // Citim elementele
        System.out.print("Introduceti elementele : ");
        for (int i = 1; i <= n; i++) {
            v[i] = scanner.nextInt();
        }

        // Afisam elementele cu indici pari crescator)
        for (int i = 2; i <= n; i += 2) {
            System.out.print(v[i] + " ");
        }
        System.out.println();

        // Afisam elementele cu indici impari descrescator
        for (int i = (n % 2 == 1 ? n : n - 1); i >= 1; i -= 2) {
            System.out.print(v[i] + " ");
        }
    }
}
