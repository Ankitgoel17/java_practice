import java.util.*;
public class guessnumber {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
            System.out.println("guess the number");
            int number=scan.nextInt();
            Random random=new Random();
            int computerguess=random.nextInt(100);
            if(number==computerguess){
                System.out.println("numbers are equal");
            }
            else if(number > computerguess){
                System.out.println("number is large");
}
else{
    System.out.println("number is smaller");
}

            
        
    }
    
}
