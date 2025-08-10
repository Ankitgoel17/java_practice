import java.util.Scanner;
public class averagemarks {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String a=scan.nextLine();
        int x=scan.nextInt();
        int y=scan.nextInt();
        int z=scan.nextInt();
        int avg=(x+y+z)/3;
        System.out.println(a);
        System.out.println(avg);


    }
    
}
