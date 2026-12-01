/*Print HALF_PYRAMID pattern using nested loops.
1
12
123
1234
 */
public class Half_Pyramid {
    public static void main(String[] args) {
        int n = 4;
        for(int line1=1;line1<=n;line1++){
            for(int line2=1;line2<=line1;line2++){
                System.out.print(line2);

            }
            System.out.println();
        }
    }
}
