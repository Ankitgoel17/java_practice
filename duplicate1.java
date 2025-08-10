import java.util.Scanner;
public class duplicate1 {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int arr[]=new int[5];
        for(int i=0;i<5;i++){
           arr[i]=scan.nextInt();
        }
        int i=0;
        for(int j=0;j<5;j++ ){
            if(arr[i]!=arr[j]){
                i++;
                arr[i]=arr[j];
            }
        }
        for(int j=0;j<=i;j++){
            System.out.print(arr[j]);
        }
        System.out.println();
    }
    
}
