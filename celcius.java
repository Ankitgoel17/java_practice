import java.util.Scanner;
public class celcius {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the fahrenight value");
        int f=scan.nextInt();
        //int c=(5/9)*(f-32);
        int c=(5*(f-32))/9;
        System.out.println("Celcius="); //int/int =int
        //dounle/int=double
        System.out.println(c);





    }
    
}
