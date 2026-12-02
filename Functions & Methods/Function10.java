public class Function10 {
    public static void RangeinPrime(int n){
        for(int i =2;i<=n;i++){
            if(Function9.isPrime(i)){
                System.out.print(i+" ");

            }
            
        
        }
        System.out.println();
        
    }
    public static void main(String[] args) {
        RangeinPrime(100);
        
    }
}
