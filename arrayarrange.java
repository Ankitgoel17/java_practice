import java.util.*;
public class arrayarrange {
public static void arrange(int n,int arr[]){
    int left=0;
    int right=n-1;
    int counter=1;
    while(left<=right){
        if(counter%2==1){
            arr[left]=counter;
            counter+=1;
            left+=1;
        }
        else{
            arr[right]=counter;
            counter+=1;
            right-=1;
        }            

    }
}
public static void main(String[] args) {
    Scanner scan=new Scanner(System.in);
    int n=scan.nextInt();
    int arr[]=new int[n];
    arrange(n,arr);
    for(int i=0;i<n;i++){
        System.out.println(arr[i]);
    }
    
}}
