package com.array;

public class CanPlaceFlowers {

    public static void main(String[] args) {
        int[] flowers = {1, 0, 0, 0, 1};
        System.out.println(canPlaceFlowers(flowers, 1));
    }

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        for (int i = 0; i < flowerbed.length; i++) {
            if (flowerbed[i] == 0) {
                boolean left = false;
                boolean right = false;
                if (i > 0 && flowerbed[i - 1] == 0) {
                    left = true;
                } else if (i == 0) {
                    left = true;
                }
                if (i < flowerbed.length - 1 && flowerbed[i + 1] == 0) {
                    right = true;
                } else if (i == flowerbed.length - 1) {
                    right = true;
                }

                if (left && right) {
                    n--;
                    flowerbed[i] = 1;
                }
            }
        }
        System.out.println("n >> " + n);
        if (n > 0) {
            return false;
        } else {
            return true;
        }
    }

    //Recurssion

    int find(int[] nums, int ind) {
        if (ind >= nums.length) {
            return 0;
        }
        int inc = 0;
        if (nums[ind] == 0
                && (ind == 0 || nums[ind - 1] == 0)
                && (ind == nums.length - 1 || nums[ind + 1] == 0)) {
            inc = 1 + find(nums, ind + 2);
        }
        int exc = find(nums, ind + 1);
        return Integer.max(inc, exc);
    }

    // DP

    int findMem(int[] nums, int ind, int[] dp) {
        if (ind >= nums.length) {
            return 0;
        }
        if (dp[ind] != -1) {
            return dp[ind];
        }
        int inc = 0;
        if (nums[ind] == 0
                && (ind == 0 || nums[ind - 1] == 0)
                && (ind == nums.length - 1 || nums[ind + 1] == 0)) {
            inc = 1 + findMem(nums, ind + 2, dp);
        }
        int exc = findMem(nums, ind + 1, dp);
        return dp[ind] = Integer.max(inc, exc);
    }
}
