import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Binary Value :");
        int n = sc.nextInt();
        int output = Binary_to_decimal(n);
        System.out.println(n + ":" + output);
    }
    public static int Binary_to_decimal(int n){
        int decimal = 0;
        int k = 1;
        while (n > 0){
            int digit = n %10;
            decimal = (digit * k) + decimal;
            n = n/10;
            k = k * 2;
        }
        return decimal;
    }
}