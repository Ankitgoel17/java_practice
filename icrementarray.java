public class icrementarray {
    public static void printarray(int[]arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
    }
    //incrementarray
    public static void incrementarray(int[]arr){
        arr=new int[7];

        int n=arr.length;
        for(int i=0;i<n;i++){
            arr[i]+=1;
        }
    }
    //printallpairs
    public static void printallpairs(int[] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                System.out.println("("+arr[i]+","+arr[j]+")");
            }
        }
    }
    //swap alternate
    public static void swapalternate(int[]arr){
        int n=arr.length;
        for(int i=0;i<n-1;i+=2){
            int temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;
        }
    }
    //unique element
    public static int unique(int[]arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            int j;
            for( j=0;j<n;j++){
                if(i!=j){
                    if(arr[i]==arr[j]){
                        break;
                    }
                }
            }
            if(j==arr.length){
                return arr[i];
            }

            }
            return Integer.MAX_VALUE;
        }
        
    
    public static void main(String[] args) {
        int[]arr={1,2,1,2,5,6,6};
        //swapalternate(arr);
       // swapalternate(arr);
        unique(arr);

        //printallpairs(arr);
        //incrementarray(arr);
        printarray(arr);
    }
    
}
