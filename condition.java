import java.util.Scanner;

public class condition {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
            System.out.println("Enter your age");

            int a=scan.nextInt();
            if(a >18){
                System.out.println("adult");
            }
            else{
                System.out.println("child");


            }

        }
    
}
