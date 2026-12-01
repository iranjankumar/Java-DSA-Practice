
/*Print the patter using nested loops.

*
**
***
****

 */

public class Star1 {
     public static void main(String[] args) {
        for(int line1 = 1;line1<=4;line1++){
            for(int line2 = 1;line2<=line1;line2++){
                System.out.print("*");
            }
            System.out.println();
        }
     }
}
