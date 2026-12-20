package com.example.leetcodedemo.test;

import org.junit.Test;


/**
 * 手写阻塞队列
 * 题目：实现一个阻塞队列，队列满时 put 阻塞，队列空时 take 阻塞。
 * 要求：用 synchronized + wait/notify，不用 BlockingQueue。
 *
 * 考察点：生产者消费者、循环数组、wait/notify
 */
public class Test_01 {

      int[] nums = new int[10];
      int putIndex = 0;
      int takeIndex = 0;
      int count = 0;

    @Test
    public  void test() {
        try {
            put(1);
            System.out.println(take());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    //  存入
    private void put(int num) throws InterruptedException {
        synchronized (this){
            // 如果没满  就加入
            if(count<nums.length){
                // 如果超了 边界  就回到起点
                if(putIndex==nums.length-1){
                    nums[0] = num;
                    putIndex= 1;
                    count++;
                }
                //  如果没超  就  直接加进去
                else{
                    nums[putIndex++] = num;
                    count++;
                }
            }else{
                //  如果队列满了  就  阻塞
                this.notify();
                this.wait();
            }
        }
    }
    //  获取
    private int  take() throws InterruptedException {
        int res = 0;
        synchronized (this){
            //  如果有数据就继续获取
            if(count>0){
                //  如果超了边界  就回到起点获取
                if(takeIndex == nums.length){
                    count--;
                    takeIndex = 1;
                    res =  nums[0];
                }
                //  如果没超  就直接返回
                else{
                    count--;
                    res =  nums[takeIndex++];
                }
            }
            // 如果  队列为空  就阻塞
            else{
                this.notify();
                this.wait();
            }

        }
        return res;
    }





}
