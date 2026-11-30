
/*keep Entering Number till user entre
 the multiple of 10 using do while loop.*/
import java.util.Scanner;

public class break2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Entre Your Number: ");
            int n = sc.nextInt();
            if(n%10==0){
                break;
            }
            System.out.println(n);
        }while(true);

        sc.close();
    }
}
