import java.util.*;
public class array2d {
    public static int[][]takeinput(){
        Scanner scan=new Scanner(System.in);
        int m=scan.nextInt();
        int n=scan.nextInt();
        int[][]arr=new int[m][n];
        System.out.println(arr.length);
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=scan.nextInt();
            }
        }return arr;
    }
    public static void rowsum(int[][]arr2d){
        int rows=arr2d.length;
        int cols=arr2d[0].length;
        int rowsum1=0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                rowsum1+=arr2d[i][j];
            }
            System.out.println(rowsum1);
        }
    }
    public static void print2darray(int[][]arr){
        int m=arr.length;
        int n=arr[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }

    }
    public static int largestcolmn(int[][]arr){
        int rows=arr.length;
        int cols=arr[0].length;
        int largest=Integer.MIN_VALUE;
        for(int j=0;j<cols;j++){
            int sum=0;
            for(int i=0;i<rows;i++){
                sum+=arr[i][j];
            }
            if(sum>largest){
                largest=sum;
            }
        }return largest;
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int[][]arr=takeinput();
        print2darray(arr);
        rowsum(arr);
        System.out.println(largestcolmn(arr));

    
}
}