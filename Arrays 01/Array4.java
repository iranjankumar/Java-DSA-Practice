
public class Array4 {
    public static int Largest(int num[]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        // find largest

        for(int i =0;i<num.length;i++){
            if(largest<num[i]){
                largest = num[i];
            }
            if(smallest>num[i]){
                smallest = num[i];
            }
        }
        System.out.println("Smallest Value is :"+smallest);
        return largest;

        // //find smallest
        // for(int i =0;i<num.length;i++){
        //     if(smallest>num[i]){
        //         smallest = num[i];
        //     }
        // }
        // return smallest;
        



    }
    public static void main(String[] args) {
        int num[]= {1,2,10 ,4,5,6};
        System.out.println("Largest Value is : "+ Largest(num));
        
    }
}
