//call by Reference (Study more about it)

public class Array2 {
    public static void update(int marks[], int nonchangeable){
        nonchangeable = 10;
        for(int i=0;i<marks.length;i++){
            marks[i]=marks[i]+1;

        }

    }
    public static void main(String[] args) {
        int marks[]={99, 98, 99};
        int nonchangeable = 5;
        update(marks, nonchangeable );
        //print our marks
        System.out.println(nonchangeable);
        for(int i=0;i<marks.length;i++){
            //marks[i]=marks[i]+1;
            System.out.print(marks[i]+" ");

        }
        System.out.println();
        

    }
}
