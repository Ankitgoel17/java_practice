import java.util.*;
public class functions {
    public static void printMyName(String name){
        System.out.println(name);
        return;

    }

    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        String name=scan.next();
        printMyName(name);//calling a function
    }
    
}
