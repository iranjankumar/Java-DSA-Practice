/*Print Hollow Rectangle using nestedloops

*****
*   *
*   *
*****

*/

public class Pattern21 {
    public static void HollowRectangle(int n , int m){
        for(int i = 1;i<=n;i++){
            for (int j = 1;j<=m;j++){
                if(i==1||j==1||j == m||i==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
                

            }
            System.out.println();
        }
        
    }

    public static void main(String[] args) {
       HollowRectangle(4, 5);
    }
}