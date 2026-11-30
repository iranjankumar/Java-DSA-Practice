
/*keep Entering Number till user entre
 the multiple of 10 using do while loop.*/
import java.util.*;
public class continue2 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         
         do{
            System.out.print("Entre the Number: ");
            int i = sc.nextInt();
            if(i%10==0){
                continue;
            }
            System.out.println("Number was: "+i);

         }while(true);

    }
}
