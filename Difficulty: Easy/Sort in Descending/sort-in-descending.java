class Solution {
    public void sortInDesc(int[] arr) {
        // code here
        Arrays.sort(arr);
        int i=0;
        int j=arr.length-1;
        
        while(i<j){
            if(arr[i]<arr[j]){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
        i++;
        j--;
        }
   
    }
}