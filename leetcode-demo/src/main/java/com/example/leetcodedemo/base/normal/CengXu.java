package com.example.leetcodedemo.base.normal;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 层序遍历
 */
public class CengXu {

    @Test
    public void test_01(){
        System.out.println("================");
        TreeNode node = TreeNode.initNode();
        //  最后进行层序遍历
        //   利用 队列的 特点
        Deque<TreeNode>  q = new ArrayDeque<>();
        //  offer  从  尾部  进行添加
        q.offer(node);
        while(!q.isEmpty()){
            // 然后从  队列中  弹出来
            TreeNode poll = q.poll();
            System.out.println(poll.val);
            //  然后 加入非空的 即可
            if(poll.left!=null){
                q.offer(poll.left);
            }
            if(poll.right!=null){
                q.offer(poll.right);
            }
        }
    }



    @Test
    public void test_02(){
        System.out.println("==================");
        TreeNode treeNode = TreeNode.initNode();
        //  最后进行层序遍历
        //  利用 队列的 特点
        Deque<TreeNode> q = new ArrayDeque<>();
        //  offer  从 尾部 进行添加
        q.offer(treeNode);
        while(!q.isEmpty()){
            //  然后从 队列中 弹出来
            TreeNode poll = q.poll();
            System.out.println(poll.val);
            //  然后加入非空的 即可
            if(poll.left!=null){
                q.offer(poll.left);
            }
            if(poll.right!=null){
                q.offer(poll.right);
            }
        }
    }

}
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    /**
     * 构造如下二叉树：
     *
     *               0
     *             /   \
     *            1     2
     *          /  \   / \
     *         3    4 5   6
     *          \
     *           7
     *
     * 前序遍历（根左右）：
     * 0 1 3 7 4 2 5 6
     *
     * 中序遍历（左根右）：
     * 3 7 1 4 0 5 2 6
     *
     * 后序遍历（左右根）：
     * 7 3 4 1 5 6 2 0
     *
     * 层序遍历（BFS）：
     * 0 1 2 3 4 5 6 7
     */
    public static TreeNode initNode(){
        // 先初始化最底层的
        TreeNode node7 = new TreeNode(7, null, null);
        TreeNode node4 = new TreeNode(4, null, null);
        TreeNode node5 = new TreeNode(5, null, null);
        TreeNode node6 = new TreeNode(6, null, null);
        TreeNode node3 = new TreeNode(3, null, node7);
        TreeNode node1 = new TreeNode(1, node3, node4);
        TreeNode node2 = new TreeNode(2, node5, node6);
        TreeNode node0 = new TreeNode(0, node1, node2);
        return node0;
    }
}