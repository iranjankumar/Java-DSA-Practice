/*Print the inverted Patter of Star using 
nesdted loops.
****
***
**
*
 */

public class Star2 {
    public static void main(String[] args) {
        int n = 4;
        for(int line1 = 1;line1<=4;line1++){
            for(int line2= 1;line2<=(n-line1+1);line2++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
