package com.jxy.my_springboot_project.test;

public class Solution {
    public static int removeDuplicates(int[] nums) {
        //边界条件判断
        if (nums == null || nums.length == 0){
            return 0;
        }

        int left = 0;
        for (int right = 1; right < nums.length; right++){
            if (nums[left] != nums[right]) {
                nums[++left] = nums[right];
            }
        }
        return ++left;
    }

    public static int singleNumber(int nums[]) {
        int result = 0;
        for (int i = 0; i < nums.length; i++){
            result ^= nums[i];
        }
        return result;
    }

    public static int[] plusOne(int[] digits) {
        int length = digits.length;

        for(int i = length - 1;i >= 0;i --){
            if(digits[i] != 9){
                digits[i] ++;
                return digits;
            }else{
                digits[i] = 0;
            }
        }

        //数组默认所有元素为0
        int[] temp = new int[length + 1];
        temp[0] = 1;
        return temp;
    }

    public static void main(String args[]){
//        int[] s = new int[]{1,1,2,2,3,4,4,5};
//        int i = removeDuplicates(s);
//        System.out.println(i);

//        int[] s1 = new int[]{1,2,2};
//        int i1 = singleNumber(s1);
//        System.out.println(i1);
        int[] s2 = new int[]{9,9,9};
        int[] ints = plusOne(s2);
    }
}
