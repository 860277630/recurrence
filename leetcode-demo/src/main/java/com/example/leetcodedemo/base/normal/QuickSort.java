package com.example.leetcodedemo.base.normal;

import org.junit.jupiter.api.Test;

public class QuickSort {

    @Test
    public void test_01(){
        System.out.println("==============");
        int[] a1 = {
                37, 12, 89, 5, 63, 21, 78, 44, 9, 56,
                100, 3, 71, 28, 95, 16, 52, 84, 7, 39,
                61, 24, 88, 11, 49, 76, 33, 67, 2, 58,
                91, 14, 46, 80, 25, 54, 99, 6, 42, 73,
                18, 65, 31, 87, 10, 57, 94, 22, 48, 69
        };
        quickSort(a1,0,a1.length-1);
        for (int i : a1) {
            System.out.print(i+"  ");
        }
    }


    /**
     * 快排
     * @param nums
     * @param left
     * @param right
     */
    public void quickSort(int[] nums,int left,int right){
        //  终止条件
        //  出现了 重合  或者左边比右边大
        if(left>=right){
            return;
        }
        // 然后就开始 找标准  正序的话  就是右边大  左边小
        int i = left;
        int j = right;
        int p = nums[i];
        //  然后不停的  循环  直到所有的 大的 数据都到了 右边   小的 数据都在 左边
        while (i<j){
            //  首先 需要  把   右边的 移动过来
            while(i<j&&nums[j]>=p){
                j--;
            }
            // 找到 之后  就 把该位置上的  数据  移动到  i的位置上  并且  i向后  移动一位
            if(i<j){
                nums[i] = nums[j];
                i++;
            }
            //  然后开始 找  左边  小的 数据
            while(i< j&&nums[i]<p){
                i++;
            }
            // 然后把 i的 位置 移动到 j的位置  并且 j的位置向前移动一位
            if(i<j){
                nums[j] = nums[i];
                j--;
            }
        }
        //  遍历完后 就 把p放在 i的位置
        nums[i] = p;
        //  然后  进行  前后的 遍历
        quickSort(nums,left,i-1);
        quickSort(nums,i+1,right);
    }
}
