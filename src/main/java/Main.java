import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.print("Podaj liczbe: ");
            int x = scan.nextInt();

            if (x < 2) {
                System.out.println("Liczba nie jest pierwsza");
                continue;
            }

            boolean czyPierwsza = true;
            for (int i = 2; i * i <= x; i++) {
                if (x % i == 0) {
                    czyPierwsza = false;
                    break;
                }
            }

            if (czyPierwsza) {
                System.out.println("Liczba jest pierwsza ");
            } else {
                System.out.println("Liczba nie jest pierwsza ");
            }
        }
    }
}
