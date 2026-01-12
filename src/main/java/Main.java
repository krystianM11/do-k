import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        char znak;

        do {
            System.out.print("Podaj znak: ");
            znak = scanner.next().charAt(0);
            System.out.println("Wpisałeś: " + znak);

        } while (znak != 'k');

        scanner.close();
    }
}
