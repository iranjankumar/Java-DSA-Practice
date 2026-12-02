public class Function7 {
    public static int sum(int a, int b){
        return a+b;
    }
    public static int sum(int a, int b, int c){
        return a+b+c;
    }
    public static void main(String[] args) {
        System.out.println("Sum1 = "+ sum(3,5));
        System.out.println("Sum2 = "+ sum(3,5,8));
        
    }
}
