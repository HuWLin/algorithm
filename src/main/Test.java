package main;


import org.omg.Messaging.SYNC_WITH_TRANSPORT;
import sort.ArraySort;
import string.IndexOf;

import java.util.Arrays;
import java.util.Random;

/**
 * 主函数，测试类
 *
 * @author HuWLin
 * */
public class Test {
    public static void main(String[] args) {
        testSort();
    }


    /*
    * 各种排序测试对比
    * */
    public static void testSort(){
        final int testLen = 50000;
        Random r = new Random();
        int[] bubble = new int[testLen];
        int[] select = new int[testLen];
        int[] insert = new int[testLen];
        int[] shell = new int[testLen];
        int[] merge = new int[testLen];
        int[] quick = new int[testLen];
        int[] count = new int[testLen];
        for(int i = 0;i < testLen;i ++){
            int n = r.nextInt(20000000);
            bubble[i] = n;
            select[i] = n;
            insert[i] = n;
            shell[i] = n;
            merge[i] = n;
            quick[i] = n;
            count[i] = n;
        }
        //冒泡排序
        long start = System.currentTimeMillis();
        ArraySort.bubbleSort(bubble);
        long end = System.currentTimeMillis();
        System.out.println("冒泡排序用时" + (end - start) + "ms");

        //选择排序
        start = System.currentTimeMillis();
        ArraySort.selectSort(select);
        end = System.currentTimeMillis();
        System.out.println("选择排序用时" + (end - start) + "ms");

        //插入排序
        start = System.currentTimeMillis();
        ArraySort.insertSort(insert);
        end = System.currentTimeMillis();
        System.out.println("插入排序用时" + (end - start) + "ms");

        //希尔排序
        start = System.currentTimeMillis();
        ArraySort.shellSort(shell);
        end = System.currentTimeMillis();
        System.out.println("希尔排序用时" + (end - start) + "ms");

        //归并排序
        start = System.currentTimeMillis();
        int[] mergeRes = ArraySort.mergeSort(merge);
        end = System.currentTimeMillis();
        System.out.println("归并排序用时" + (end - start) + "ms");

        //归并排序
        start = System.currentTimeMillis();
        ArraySort.quickSort(quick);
        end = System.currentTimeMillis();
        System.out.println("快速排序用时" + (end - start) + "ms");

        //计数排序
        start = System.currentTimeMillis();
        ArraySort.countSort(count);
        end = System.currentTimeMillis();
        System.out.println("计数排序用时" + (end - start) + "ms");

//        for(int i = 0;i < testLen;i ++){
//            System.out.format("%d,%d,%d,%d,%d,%d,%d\n",bubble[i],select[i],insert[i],shell[i],mergeRes[i],quick[i],count[i]);
//        }
    }

}
