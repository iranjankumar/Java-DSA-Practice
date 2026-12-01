/*Print CHARACTER pattern using nested loops.
A
BC
DEF
GHIJ
  */

public class Character {
    public static void main(String[] args) {
       // char Aplha1 = 10;
       int n =4;
       char ch ='A';
        for(int line1=1;line1<=n;line1++){
            for(int line2 =1;line2<=line1;line2++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();

        }
    }
}