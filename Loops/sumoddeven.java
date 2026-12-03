import java.util.*;
public class sumoddeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        int evenSum = 0;
        int oddSum = 0;
        System.out.print("Enter how many numbers: ");
         int n = sc.nextInt();

         for(int i =1;i<=n;i++){
            int num = sc.nextInt();
            if(num%2==0){
                evenSum +=num;
            }else{
                oddSum+=num;
            }
         }
         System.out.println("Total Even Sum: "+evenSum);
         System.out.println("Total Odd Sum: "+oddSum);

        sc.close();


    }
}
