public class Function6 {
    public static void BinCoeff(int n, int r){
        
        int fact_n = Function5.factorial(n); // function5 is a program to calculate factorial.
        int fact_r = Function5.factorial(r);
        int fact_nmr = Function5.factorial(n-r);
        int binCoeff = fact_n / (fact_r * fact_nmr);
        System.out.println("Binomial Coefficent = "+ binCoeff);

    }
    public static void main(String[] args) {
        BinCoeff(5, 2);
        
        
    }
}
