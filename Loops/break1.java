// Print number 1 to 5 and use break at number 3 using for loop and break statemnet.


public class break1 {
    public static void main(String[] args) {
        for(int i =1;i<=5;i++){
            if(i==3){
                break;
            }
            System.out.println(i);
        }
        System.out.println("I am out of the Lopp.");
    }
}
