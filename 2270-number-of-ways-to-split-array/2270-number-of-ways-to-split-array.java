class Solution {
    public int waysToSplitArray(int[] nums) {
        int c=0;
        long arr[]=new long[nums.length];
        arr[0]=nums[0];
        for(int i=1;i<arr.length;i++){
            arr[i]=nums[i]+arr[i-1];
        }
        for(int i=0;i<arr.length;i++){
            if(i==arr.length-1) break;
            if(arr[i]>=(arr[arr.length-1]-arr[i])){
                c++;
            }
        }
        return c;
    }
}