public class Pattern27 {
    public static void Solid_Rohmbus(int n){
        for(int i = 1;i <=n;i++){
            for(int j= 1;j<=n-i;j++){
                System.out.print(" ");

            }
            for(int j =1;j<=n;j++){ //j<=i to print inverted rotated halt pyramid.
                System.out.print("*");

            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Solid_Rohmbus(5);
        
    }
}
