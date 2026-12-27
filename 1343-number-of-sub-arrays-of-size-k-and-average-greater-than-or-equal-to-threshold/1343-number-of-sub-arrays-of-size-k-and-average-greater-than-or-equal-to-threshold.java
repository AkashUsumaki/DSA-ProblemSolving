class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int curSum=0;
        for(int i=0;i<k;i++){
            curSum+=arr[i];
        }
        int count = 0;
        if((curSum/k)>=threshold){
                count++;
            }
        for(int i=k;i<arr.length;i++){
            curSum += arr[i] - arr[i-k];
             int avg = (curSum/k);
            if(avg>=threshold){
                count++;
            }
        }
        return count;
    }
}