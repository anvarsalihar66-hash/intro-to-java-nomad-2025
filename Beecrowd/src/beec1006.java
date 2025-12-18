import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double A = sc.nextDouble(), B = sc.nextDouble(), C = sc.nextDouble();
        System.out.printf("MEDIA = %.1f%n", (A * 2 + B * 3 + C * 5) / 10);
    }
}