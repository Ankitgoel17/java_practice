import java.util.Scanner;
public class array2 {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int [][] arr=new int[3][5];
        for(int i=0;i<3;i++){
            for(int j=0;j<5;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<5;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("enter the number:");
        int number=scan.nextInt();
       for(int i=0;i<3;i++){
        for(int j=0;j<5;j++){
            if(arr[i][j]==number){
                System.out.println("index found:"+"("+i+"," + j+")");
            }
        }
       }
    }
    
}

