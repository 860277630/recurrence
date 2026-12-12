package com.example.leetcodedemo.base.normal;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 深度优先搜索   岛屿问题
 * 输入：grid = [
 *   ['1','1','0','0','0'],
 *   ['1','1','0','0','0'],
 *   ['0','0','1','0','0'],
 *   ['0','0','0','1','1']
 * ]
 * 输出：3
 */
public class DfsTest {

    @Test
    public void Test_01(){
        char[][] grid = new char[][]{
                {'1','1','0','0','0'},
                {'1','1','0','0','0'},
                {'0','0','1','0','0'},
                {'0','0','0','1','1'}
        };
        int dfsCount = 0;
        //  首先是深度优先搜索
        //  递归主要是用于  将1 附近的  岛屿 标记为0
        for (int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[0].length; c++){
                // 然后进行判断  是否找到了 陆地  '1'
                if(grid[r][c]=='1'){
                    // 找到 '1'  就将它连着的  陆地标记为  海洋  使用深度优先搜索
                    dfsCount ++ ;
                    dfs(grid,r,c);
                }
            }
        }
        System.out.println("dfsCount:" +dfsCount);

        char[][] grid1 = new char[][]{
                {'1','1','0','0','0'},
                {'1','1','0','0','0'},
                {'0','0','1','0','0'},
                {'0','0','0','1','1'}
        };
        //  然后就是广度优先搜索
        System.out.println("bfsCount:" + bfs(grid1));

    }

    //  基本思路  就是  找到  为  ‘1’  就将它 和它相连  的  岛屿  标记为 '0'
    /**
     *  深度优先搜索
     * @param grid
     * @param r  row  行的下标
     * @param c  col  列的下标
     */
    public void dfs(char[][] grid,int r,int c){
        //  终止条件  就是超了边界 或者  找到了  0
        if(r >= grid.length || r < 0||c>= grid[0].length|| c<0 || grid[r][c]=='0'){
            return;
        }
        // 然后就 把  陆地  标记为海洋
        grid[r][c] = '0';
        //  然后  上下左右  再次进行遍历
        dfs(grid,r-1,c);
        dfs(grid,r+1,c);
        dfs(grid,r,c-1);
        dfs(grid,r,c+1);
    }


    /**
     * 广度优先搜索
     * 广度优先搜索 是利用  队列   的特点
     * 思路 和  深度优先搜索 基本  一致    将 搜索到的   陆地  的 上下左右  进行标记
     * @param grid
     *
     *
     */
    public int bfs(char[][] grid){
        int bfsCount = 0;
        // 进行遍历
        for (int i = 0; i< grid.length; i++){
            for(int j = 0;j<grid[0].length;j++){
                // 然后就开始 找 陆地
                if(grid[i][j] == '1'){
                    //如果找到了  陆地  就 创建队列 将 陆地的位置存储 起来
                    bfsCount++;
                    Deque<int[]> q = new ArrayDeque<>();
                    q.offer(new int[]{i,j});
                    //  然后定义  临时变量  用于   遍历相连的地方
                    int[][]  area = new int[][]{{0,1},{0,-1},{1,0},{-1,0}};
                    // 然后就在 栈里面 不停的  上下左右去 寻找  陆地的 并把他们 标记为 海洋
                    while (!q.isEmpty()){
                        // 把对应的 位置  标记为  海洋
                        int[] poll = q.poll();
                        grid[poll[0]][poll[1]] = '0';
                        // 然后上下左右 只要满足条件 就加入到队列中
                        for (int[] ints : area) {
                            // 只要不越界 并且是  陆地  就  加入到 队列中
                            if((poll[0] + ints[0]) >= 0 && (poll[0] + ints[0])<grid.length&&
                                    ((poll[1] + ints[1])>=0)&&((poll[1] + ints[1])<grid[0].length)&&
                                            grid[poll[0] + ints[0]][poll[1] + ints[1]] == '1'){
                                //  offer  从尾部 入
                                q.offer(new int[]{poll[0] + ints[0],poll[1] + ints[1]});
                            }
                        }
                    }
                }
            }
        }
        return bfsCount;
    }

}
