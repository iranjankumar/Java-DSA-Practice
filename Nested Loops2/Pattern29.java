public class Pattern29 {
    public static void Print_Daimond(int n){
        for(int i=1;i<=n;i++){
            for(int j =1;j<=(n-i);j++){
                System.out.print(" ");

            }
            for( int j=1;j<=2*(i-1) ;j++){
                System.out.print("*");

            }
            System.out.println();
        }
        //Part -2
        for(int i=n;i>=1;i--){
            for(int j =1;j<=(n-i);j++){
                System.out.print(" ");

            }
            for( int j=1;j<=2*(i-1) ;j++){
                System.out.print("*");

            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Print_Daimond(5);
        
    }
}
