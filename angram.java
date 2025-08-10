import java.util.*;
public class angram {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
            String a =scan.nextLine();
            String b=scan.nextLine();
            char arrA[]= a.toCharArray();
            char arrB[]= b.toCharArray();
            Arrays.sort(arrA);
            Arrays.sort(arrB);
            if(Arrays.equals(arrA,arrB)){
                System.out.println("true");
            }
            else{
                System.out.println("false");
            }}}
           