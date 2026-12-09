public class Array023 {
    public static void Kadanes(int num[]){
        int Maxsum = Integer.MIN_VALUE;
        int CurrSum = 0;

        for(int i = 0;i<num.length;i++){
            CurrSum = CurrSum+num[i];
            if(CurrSum<0){
                CurrSum = 0;
            }
            Maxsum = Math.max(CurrSum, Maxsum);
        }
        System.out.println("Our Max Sum = "+ Maxsum);

    }
    public static void main(String[] args) {
        int num[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        Kadanes(num);
    }
}
