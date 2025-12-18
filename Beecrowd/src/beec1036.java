import java.util.Scanner;
public class Main1036 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        double A=sc.nextDouble(), B=sc.nextDouble(), C=sc.nextDouble();
        double delta=B*B-4*A*C;
        if(A!=0 && delta>=0){
            double R1=(-B+Math.sqrt(delta))/(2*A);
            double R2=(-B-Math.sqrt(delta))/(2*A);
            System.out.printf("R1 = %.5f\nR2 = %.5f\n", R1,R2);
        } else System.out.println("Impossivel calcular");
    }
}