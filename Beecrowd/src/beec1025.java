import java.util.Scanner;
public class Main1025 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt(), b=sc.nextInt(), c=sc.nextInt(), d=sc.nextInt();
        int max1=Math.max(a,b), max2=Math.max(c,d);
        System.out.println(Math.max(max1,max2));
    }
}