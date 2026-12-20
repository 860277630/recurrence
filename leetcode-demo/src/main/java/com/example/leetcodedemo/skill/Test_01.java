package com.example.leetcodedemo.skill;


import java.util.ArrayDeque;
import java.util.Queue;

/**
 * 二叉树 层序遍历
 * 层序遍历  就是利用  队列的性质
 */
public class Test_01 {
    public static void main(String[] args) {
        TreeNode treeNode = TreeNode.initNode();
        //  然后进行层序遍历
        //  定义队列
        Queue<TreeNode> treeNodes = new ArrayDeque<>();
        // 然后把头节点 放入队列中
        treeNodes.add(treeNode);
        // 然后开始遍历
        while(!treeNodes.isEmpty()){
            // 然后弹出来
            TreeNode node = treeNodes.poll();
            System.out.println(node.val);
            // 然后进行入栈
            //  先左后右
            if(node.left!=null){
                treeNodes.add(node.left);
            }
            if(node.right!=null){
                treeNodes.add(node.right);
            }
        }
    }
}
