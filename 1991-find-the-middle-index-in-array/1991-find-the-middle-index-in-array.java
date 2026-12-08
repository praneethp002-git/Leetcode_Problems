class Solution {
    public int findMiddleIndex(int[] nums) {
        int arr[]=new int[nums.length];
        int ar[]=new int[nums.length];
        arr[0]=nums[0];
        ar[nums.length-1]=nums[nums.length-1];
        for(int i=1;i<nums.length;i++){
            arr[i]=arr[i-1]+nums[i];
        }
        for(int i=nums.length-2;i>=0;i--){
            ar[i]=ar[i+1]+nums[i];

        }
        for(int i=0;i<nums.length;i++){
            int l=0;
            int r=0;
            // if(i==nums.length-1) break; 
            if(i==0) l=0;
            else l=arr[i-1];
             if(i==nums.length-1) r=0;
            else r=ar[i+1];
            if(l==r) return i;
             
        }
    // if(arr[1]==0) return 0;
    // if(ar[ar.length-2]==0) return ar.length-1;
        return -1;
    }
}