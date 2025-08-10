import java.util.Scanner;

public class function3 {
    public static void primenumber(int n){
        for(int i=2;i<=n;i++){
            boolean isprime=true;
            for(int j=2;j<=(i-1);j++){
            if(i%j==0){
                isprime=false;
                break;
            }
        }
        if(isprime)
            System.out.println(i);

        }
    
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        primenumber(a);
    }
    
}
