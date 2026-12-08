class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ii=0;
        long min=Long.MAX_VALUE;
     long arr[]=new long[nums.length];
     arr[0]=nums[0];
     for(int i=1;i<nums.length;i++){
        arr[i]=nums[i]+arr[i-1];
     }
     for(int i=0;i<arr.length;i++){
       long p=arr[i]/(i+1);
       long q=0;
       if(i!=arr.length-1){q=(arr[arr.length-1]-arr[i])/(arr.length-i-1);}
       long r=(long)Math.abs(p-q);
       if(r<min){
        min=r;
        // break;
        ii=i;
       }
     }
     return ii;
    }
}