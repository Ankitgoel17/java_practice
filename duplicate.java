import java.util.Scanner;

public class duplicate {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);

        int arr[]=new int[5];
        for(int i=0;i<5;i++){
            arr[i]=scan.nextInt();
        }
        int i=0;
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j]+" ");
        }
        System.out.println();
        for(int j=1;j<arr.length;j++){
            if(arr[i]!=arr[j]){
                i++;
                arr[i]=arr[j];
            }
        }
           for(int j=0;j<=i;j++){
            System.out.print(arr[j]);
           }


    }
    
}
