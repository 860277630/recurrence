package com.example.leetcodedemo.skill;

/**
 * 快排测试
 */
public class Test_04 {
    public static void main(String[] args) {
        //int a[] = {5, 7, 4, 8, 6, 1};
        int a[] = {
                73, 12, 98, 45, 67, 23, 89, 10, 56, 34,
                78, 91, 5, 43, 66, 21, 87, 14, 39, 100,
                2, 58, 76, 19, 84, 33, 61, 8, 95, 27,
                70, 16, 50, 92, 41, 63, 6, 88, 25, 54,
                11, 80, 37, 69, 4, 97, 29, 82, 18, 47,
                60, 7, 75, 31, 86, 13, 57, 22, 99, 35,
                68, 9, 44, 72, 26, 81, 15, 52, 96, 28,
                64, 3, 77, 20, 53, 90, 36, 71, 17, 49
        };
        quickSort(a,0,a.length-1);
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }

    /**
     * 快排逻辑
     * @param array
     * @param left
     * @param right
     */
    public static void quickSort(int[] array,int left ,int right){
        //终止条件  当left 大于等于  right  就直接结束
        if(left >= right){
            return;
        }
        //  如果没有  重合  就   就继续移动
        int i = left;
        int j = right;
        int p = array[i];
        // 然后进行  移动
        //  循环的  进行移动元素
        while(i < j){
            //  因为  是正序  所以要把  大的   移动到 右边
            //  while  循环  直到  右边的出现了  比较小的
            //  这样的话  就在右边找到了  比 p 小的  元素
            //  这里默许  将等值的元素  留在右边
            while(i< j && array[j] >= p){
                j--;
            }
            //  然后把 比 P 小的元素  移动到  i 的位置  并且  i  向后  推一位
            if(i < j){
                // 那么就 将i 的位置  和  j的位置进行替换
                array[i] = array[j];
                // 并且向后移动一位
                i++;
            }
            // 右边移动过了  就  开始移动左边  直到  出现  比  p 大的元素
            while(i < j && array[i] < p){
                i++;
            }
            // 然后把  比 P大的 元素  和  j  位置上的进行交换
            if(i< j){
                array[j] =  array[i];
                //  并且  j  再向前移动一位
                j -- ;
            }
            //  这样   左右就找了  一遍
            //  继续循环  直到  i 和  j进行重合
        }
        //  最后  i 和 j进行了重合  就把  p  放在  i的位置上
        array[i] = p;
        //  然后 将 i 的前后  分别进行  下一层递归
        quickSort(array,left,i-1);
        quickSort(array,i+1,right);

    }
}
