import java.util.Scanner;
public class array1 {
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        int []arr=new int[5];
        boolean pairFound=false;
        for(int i=0;i<5;i++){
            arr[i]=scan.nextInt();
            
        }
        System.out.println("Enter an element:");
        int num=scan.nextInt();
        for(int i=0;i<5;i++){
            for(int j=4;j>0;j--){
                if(arr[i]+arr[j]==num){
                    System.out.println(i+","+j);
                    pairFound=true;
                }
                }
            }
            if( pairFound=false){
                System.out.println("not found");
            }
        }

    }
    

