import java.util.*;
public class fibonaci {
    public static void main(String[] args) {
        int t1=0;
        int t2=1;
        int sum=0;
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        System.out.println(t1);
        for(int i=0;i<n;i++){
            t1=t2;
            t2=sum;
            sum=t1+t2;
            System.out.println(sum);
        }

        
    }

    
}
