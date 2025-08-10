import java.util.*;
public class function2 {
    public static boolean checknumber(int n){
    int a=0;
    int b=1;
    int c;
    while(a<n){
        c=a+b;
        a=b;
        b=c;
    }
    if(a==n){
        return true;
    }
    else{
        return false;
    }}
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        boolean c=checknumber(a);
        System.out.println(c);
    }

    
}
