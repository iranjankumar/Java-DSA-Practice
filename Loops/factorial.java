//print the factorial of a given number using for loop.

import java.util.*;
public class factorial {
    public static void main(String[] args) {
        System.out.print("Enter the Number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact = 1;
        for(int i =1;i<=n;i++){
            fact = fact*i;
        }
        System.out.println("Factorial = "+fact);
        sc.close();

    }
}
