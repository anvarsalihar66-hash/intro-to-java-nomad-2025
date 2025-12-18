import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double A = sc.nextDouble(), B = sc.nextDouble();
        System.out.printf("MEDIA = %.5f%n", (A * 3.5 + B * 7.5) / 11);
    }
}