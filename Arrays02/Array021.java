//Brute force problem , max subarray sum
//tc = n3.

public class Array021 {
    public static void Max_Subarray_Sum(int num[]){
        int currsum = 0;
        int maxsum = Integer.MIN_VALUE;
        for(int i =0;i<num.length;i++){
            int start = i;
            
            for(int j=i;j<num.length;j++){
                int end = j;
                currsum = 0;
                for(int k=start;k<=end;k++){
                    currsum+=num[k];

                }
                System.out.println(currsum);
                if(maxsum<currsum){
                    maxsum = currsum;
                }
                
            }
        }
        System.out.println("Max Sum = "+maxsum);
    }
     public static void main(String[] args) {
        int num[]={2,4,6,8,10};
        Max_Subarray_Sum(num);
     }
}
