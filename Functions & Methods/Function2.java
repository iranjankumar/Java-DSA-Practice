import java.util.*;
public class Function2 {
    public static void calculateSum(int num1, int num2){ //Parameters or formal parameters num1 and num2.
        //Agar mujhe sum ko main function ke ander print hai to void ko int mein change krna padega.
        int sum = num1+num2;
        System.out.println("sum = "+ sum);//or s.o.p ko yaha se shift kr ke main function mein likhna hoga.
        return ; // phir mujhe return sum krna hoga.
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter the Value of b: ");
        int b = sc.nextInt();
        
        sc.close();
        calculateSum(a, b); //a and b are called here arguments or actual parameters.
        //System.out.println("sum = "+ sum);

        
    }
}
