import java.util.Scanner;
public class basicarr {
    public static void main(String args[]){
        /*Scanner scan = new Scanner(System.in);
        int size=scan.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=0;i<size;i++){
            System.out.println(arr[i]);
     } */
//2:linear search
    /*Scanner scan=new Scanner(System.in);
    int[] arr=new int[25];
    for(int i=0;i<5;i++){
        arr[i]=scan.nextInt();
    }
    System.out.print("Enter an number");
    int num=scan.nextInt();
    boolean found=false;
         if(arr[i]==num){
         System.out.println(i);
        }
        }/* */


//maximum minimum
  /*Scanner scan=new Scanner(System.in);
   int size=scan.nextInt();
   int[] arr=new int[size];
   for(int i=0;i<size;i++){
    arr[i]=scan.nextInt();
   }
   int max=arr[0];
   int min=arr[0];
   for(int i=0;i<size;i++){
    if(arr[i]>max){
        max=arr[i];
    }
   }
   for(int i=0;i<size;i++){
    if(arr[i]<min){
        min=arr[i];
    }
   }
   System.out.println("max="+max);
   System.out.println("min="+min);/* */

//4:array is sorted
Scanner scan=new Scanner(System.in);
    int []arr=new int[25];
    boolean isascending=true;

    for(int i=0;i<5;i++){
        arr[i]=scan.nextInt();
    }
    for(int i=0;i<4;i++){
        if(arr[i]>arr[i+1]){
            isascending=false;
        }
    }
    if(isascending){
        System.out.println("array is sorted");
    }
    else{
        System.out.println("array is not sorted");
    }
}


}


    

