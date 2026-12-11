import java.util.Scanner;

public class Factorial {

    public static int fact(int n){
        if (n==0||n==1) {
            return 1;
        }
        return n*fact(n-1);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number : to find Factorial:");
        int n = sc.nextInt();
        int x = fact(n);
        System.out.println("Factorial is :"+x);
        sc.close();
    }
}
