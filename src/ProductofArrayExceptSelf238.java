class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer=new int[nums.length];
        // for(int i=0; i<nums.length; i++) {
        //     answer[i]=1;
        //     for(int j=nums.length-1; j>=0; j--) {
        //         if(j!=i) {
        //             answer[i]=answer[i]*nums[j];
        //         }
        //     }
        // }
        // return answer;

        // for(int i=0; i<nums.length; i++) {
        //     int j=i-1, k=i+1, l=1, r=1;
        //     while(j>=0) {
        //         l=l*nums[j];
        //         j--;
        //     }
        //     while(k<nums.length) {
        //         r=r*nums[k];
        //         k++;
        //     }
        //     answer[i]=l*r;
        // }
        // return answer;

        // int i=0;
        // int[] left = new int[nums.length];
        // int[] right = new int[nums.length];
        // while(i<nums.length) {
        //     if(i==0) {
        //         left[i]=1;
        //     } else {
        //         left[i]=left[i-1]*nums[i-1];
        //     }
        //     i++;
        // }    
        // int j=nums.length-1;
        // while(j>=0) {
        //     if(j==nums.length-1) {
        //         right[j]=1;
        //     } else {
        //         right[j]=right[j+1]*nums[j+1];
        //     }
        //     j--;
        // }
        // for(int k=0; k<nums.length; k++) {
        //     answer[k]=left[k]*right[k];
        // }
        // return answer;

        int i=0, right=1;
        while(i<nums.length) {
            if(i==0) {
                answer[i]=1;
            } else {
                answer[i]=answer[i-1]*nums[i-1];
            }
            i++;
        }
        int j=nums.length-1;
        while(j>=0) {
            if(j==nums.length-1) {
                answer[j]=answer[j]*1;
            } else {
                right*=nums[j+1];
                answer[j]*=right;
            }
            j--;
        }
        return answer;
    }
}