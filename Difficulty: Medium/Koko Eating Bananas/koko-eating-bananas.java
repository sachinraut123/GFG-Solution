class Solution {
    public int kokoEat(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        int i=1;
        int j=arr[arr.length-1];
        int ans=0;
        
        while(i<=j){
            int mid = i+(j-i)/2;
            
            boolean flag = find(arr,k,mid);
            if(flag==true) {
                ans = mid;
                j=mid-1;
            }else{
                i=mid+1;
            }
        }
        return ans;
    }
    
    public boolean find(int[] arr,int k, int speed){
        int hours = 0;
        for(int i=0; i<arr.length; i++){
            hours += (arr[i]+speed-1)/speed;
            if(hours>k){
                return false;
            }
        }
        return true;
    }
}
