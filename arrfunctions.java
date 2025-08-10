import java.util.*;
public class arrfunctions {
    //function to take input
    public static int[] takeinput(){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int [] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        return arr;
    }
    //function to print arr
    public static void printarr(int[]arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
    //arr sum function
    public static int sum(int arr[]){
        int ans=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            ans+=arr[i];
        }
        return ans;
    }
    //find largest element
    public static int largest(int []arr){
        int a=arr[0];
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]>a){
                a=arr[i];
            }
        }
        return a;
        
    }
    //function for linear search
    public static int linearsearch(int a,int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]==a){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int arr[]=takeinput();
        printarr(arr);
        int sum1=sum(arr);
        System.out.println("sum="+sum1);
        int largest=largest(arr);
        System.out.println("largest element="+largest);
        System.out.println("Enter an element you want to search");
        int p=scan.nextInt();
        int search=linearsearch(p, arr);
        System.out.println(search);
    }
    
}
