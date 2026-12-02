import java.util.*;
public class Function3 {
    public static void swap(int a, int b){/*
        if i pass the the int hte function swap(int a , int b)  then its value is in the function only
        it works only in the function not out side the this function*/
        //swap
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the num a: ");
        int a = sc.nextInt();
        System.out.print("Enter the num b: ");
        int b = sc.nextInt();
        /*
        System.out.println("a = " + a);
        System.out.println("b = " + b);
         */
        swap(a, b); /*
        If i print the value of a and b in
        in th main function then it return its original value 
        because swa(a,b) makes the copy of parameter
        swap(int a, int b) then it is called call by value. */
        sc.close();
    }
}
