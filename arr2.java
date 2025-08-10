public class arr2 {
    static int tripletsum(int[]arr,int target ){
        int n=arr.length;
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;j<n;j++){
                    if(arr[i]+arr[j]+arr[k]==target){
                        ans++;
                    }
                }
            }
            return ans;
        }

    }
    
}
