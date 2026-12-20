package com.example.leetcodedemo.JianZhiOffer.JZ84;

class TreeNode {
  int val = 0;
  TreeNode left = null;
  TreeNode right = null;
  public TreeNode(int val) {
    this.val = val;
  }
}

/**
 * @description:
 * @author: wjl
 * @date: 2026/9/23
 */

public class Demo_01 {
    int res = 0;
    /**
     * 代码中的类名、方法名、参数名已经指定，请勿修改，直接返回方法规定的值即可
     *
     *
     * @param root TreeNode类
     * @param sum int整型
     * @return int整型
     */
    public int FindPath (TreeNode root, int sum) {
        // write code here
        //  先枚举所有 的点
        if(root == null){return res;}
        // 然后 以每一个  作为根节点  进行  寻找
        find(root, sum);
        FindPath(root.left,sum);
        FindPath(root.right,sum);
        return res;
    }
    // 进行寻找
    private void find(TreeNode root, int sum){
        if(root == null){
            return;
        }
        // 然后进行终止条件判断
        if(sum == root.val){
            res++;
        }
        // 然后寻找下一个
        find(root.left,sum - root.val);
        find(root.right,sum - root.val);
    }
}
