public class Array6 {
    public static void Reverse(int Num[]){
        int first = 0;
        int last = Num.length-1;
        while(first<last){
            int temp = Num[last];
            Num[last] = Num[first];
            Num[first] = temp;
            first++;
            last--;
        }
    }
    public static void main(String[] args) {
        int Num[]={2,4,6,8,10};
        Reverse(Num);

        //Print Array
        for(int i= 0;i<Num.length;i++){
            System.out.print(Num[i]+" "); 
        }
        System.out.println();

    }
    
}
