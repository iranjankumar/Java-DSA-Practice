public class Function5 {
    public static /*void */ int factorial(int n){
        int f = 1;
        for(int i =1;i<=n;i++){
            f = f*i;
        }
        //System.out.println("Factorial = "+ f);
        return f;
    }
    public static void main(String[] args) {
       // factorial(7);
       System.out.println("Factorial = "+factorial(7));
        
    }
}
