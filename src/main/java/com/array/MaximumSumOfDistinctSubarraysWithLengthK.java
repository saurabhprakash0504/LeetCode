package com.array;

import java.util.HashSet;
//YT- code story with MiK
public class MaximumSumOfDistinctSubarraysWithLengthK {

    public static void main(String[] args) {
        int[] nums= {1,5,4,2,9,9,9};
        int k = 3;
        System.out.println(maximumSubarraySum(nums, k));;
    }

    public static long maximumSubarraySum(int[] nums, int k) {
        HashSet<Integer> set= new HashSet<Integer>();
        int l =0;
        int r =0;
        Long maxi = 0L;
        Long curr =0L;
        while(r < nums.length){
            if(set.contains(nums[r])){
                while(nums[l] != nums[r]){
                    curr = curr - nums[l];
                    set.remove(nums[l]);
                    l++;
                }
                set.remove(nums[l]);
                curr = curr - nums[l];
                l++;
            }
            set.add(nums[r]);
            curr = curr + nums[r];
            if(r-l+1 == k){
                maxi = Long.max(curr, maxi);
                curr = curr - nums[l];
                set.remove(nums[l]);
                l++;
            }
            r++;
        }
        return maxi;
    }
}
