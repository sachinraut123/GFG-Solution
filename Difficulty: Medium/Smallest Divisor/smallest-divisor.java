class Solution {
    int smallestDivisor(int[] arr, int k) {
        // Code here
        int low=1;
        
        int ans=0;
        int max=0;
        
        for(int i=0; i<arr.length; i++){
            max = Math.max(arr[i],max);
            
        }
        int high = max;
        while(low<=high){
            int mid = low+(high-low)/2;
            int sum=0;
            
            for(int i=0; i<arr.length; i++){
                    sum+=(arr[i]+mid-1)/mid;
            }
            if(k>=sum){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        
        }
        return ans;
    }
}