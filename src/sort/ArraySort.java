package sort;

import java.util.Arrays;

/**
 * 各种排序方法(从小到大）
 * 1.冒泡排序
 * 2.选择排序
 * 3.插入排序
 * 4.希尔排序
 * 5.归并排序
 * 6.快速排序
 * 7.计数排序
 * 解释：
 *  稳定：排序前a=b并且a在b的前面，排序后a依然在b的前面
 *  不稳定：以上反之
 * @author HuWLin
 *
 * */
public class ArraySort {
    /*
    * 冒泡排序
    * 稳定
    * 时间复杂度为：
    *   最好情况为O(n)
    *   最坏情况为O(n ^ 2)
    *   平均O(n ^ 2)
    * 空间复杂度为O(1)
    * @param nums
    *       传入数组
    * */
    public static void bubbleSort(int[] nums){
        int len = nums.length;
        for(int i = 0;i < len;i ++){
            //用来存放是否时排序好的，如果途中没有进行过交换直接结束，防止浪费时间
            boolean completed = true;
            for(int j = 1;j < len - i;j ++){
                if(nums[j - 1] > nums[j]){
                    int tmp = nums[j];
                    nums[j] = nums[j - 1];
                    nums[j - 1] = tmp;
                    completed = false;
                }
            }
            //全程没有经过换位置就说明是有顺序的直接结束
            if(completed){
                break;
            }
        }
    }

    /*
    * 选择排序
    * 不稳定
    * 时间复杂度为O(n ^ 2)
    * 空间复杂度为O(1)
    * @param nums
    *       传入数组
    * */
    public static void selectSort(int[] nums){
        int len = nums.length;
        for(int i = 0;i < len;i ++){
            //用来存放最小的数的下标
            int min = i;
            //找到最小的数下表
            for(int j = i;j < len;j ++){
                if(nums[j] < nums[min]){
                    min = j;
                }
            }
            //把最小的数交换给第i个
            int tmp = nums[min];
            nums[min] = nums[i];
            nums[i] = tmp;
        }
    }

    /*
     * 插入排序
     * 稳定
     * 时间复杂度为：
     *   最好情况为O(n)
     *   最坏情况为O(n ^ 2)
     *   平均O(n ^ 2)
     * 空间复杂度为O(1)
     * @param nums
     *       传入数组
     * */
    public static void insertSort(int[] nums){
        int len = nums.length;
        for(int i = 0;i < nums.length;i ++){
            int k = i;
            while(k > 0){
                //往前找，比自己大就交换
                if(nums[k] < nums[k - 1]){
                    int tmp = nums[k];
                    nums[k] = nums[k - 1];
                    nums[k - 1] = tmp;
                }else {
                    break;
                }
                k --;
            }
        }
    }

    /*
     * 希尔排序
     * 不稳定
     * 时间复杂度为：
     *   最好情况为O(n ^ 1.3)
     *   最坏情况为O(n log ^ 2n)
     *   平均O(n log2 n)
     * 空间复杂度为O(1)
     * @param nums
     *       传入数组
     * */
    public static void shellSort(int[] nums){
        int len = nums.length;
        //gap是一个增量
        for(int gap = len / 2;gap > 0;gap /= 2){
            //从最小增量开始遍历数组
            for(int i = gap;i < len;i ++){
                int j = i;
                //这里就是插入排序，只不过减一变成了减gap
                while(j - gap >= 0 && nums[j] < nums[j - gap]){
                    int tmp = nums[j];
                    nums[j] = nums[j - gap];
                    nums[j - gap] = tmp;
                    j -= gap;
                }
            }
        }
    }

    /*
     * 归并排序
     * 稳定
     * 时间复杂度为：O(n log n)
     * 空间复杂度为O(n)
     * @param nums
     *       传入数组
     * @return
     *       返回排好序的数组
     * */
    public static int[] mergeSort(int[] nums){
        int len = nums.length;
        //长度为1的时候直接返回本身
        if(len < 2){
            return nums;
        }
        //取中间分成两个数组
        int mid = len / 2;
        int[] left = Arrays.copyOfRange(nums,0,mid);
        int[] right = Arrays.copyOfRange(nums,mid,len);
        //这边进行了一个递归，一直找到长度为1的数组开始计算
        //先是拿出前两个比，再拿出前四个，再拿出前八个，以此类推，两部分进行分治
        return merge(mergeSort(left),mergeSort(right));
    }

    /*
    * 所需要用到的额外空间，将两个数组排好序的数组合成一个数组，递归会使最小长度为一，所以每一次用到的都是拍好的
    *
    * @param left
    *       数组前半部分
    * @param right
    *       数组后半部分
    *
    * @return
    *       返回两部分组合排序后的数组
    * */
    private static int[] merge(int[] left,int[] right){
        int[] res = new int[left.length + right.length];
        //在此基础上两个数组都是排序好的，此处将两个数组组合成一个数组
        for(int l = 0,r = 0,i = 0;i < res.length;i ++){
            if(l >= left.length){
                res[i] = right[r ++];
            }else if(r >= right.length){
                res[i] = left[l ++];
            }else if(left[l] < right[r]){
                res[i] = left[l ++];
            }else {
                res[i] = right[r ++];
            }
        }
        return res;
    }

    /*
     * 快速排序
     * 不稳定
     * 时间复杂度为：
     *  最坏:O(n ^ 2)
     *  最好:O(n log2 n)
     *  平均:O(n log2 n)
     * 空间复杂度为O(n log2 n)
     * @param nums
     *       传入数组
     * */
    public static void quickSort(int[] nums){
        //进行递归
        quick(nums,0,nums.length - 1);
    }

    //核心功能进行递归
    private static void quick(int[] nums,int left,int right){
        if(left < right){
            //每次把最左边的当最一个key值，进行比较，此处运用双指针，l为左边，r为右边
            int l = left,r = right,key = nums[left];
            while(l < r){
                //当最右边指针的值大于key，向左移动
                while(l < r && nums[r] >= key){
                    r --;
                }
                //在满足条件的情况下，将左边指针内容填到右边，因为上面有存key值不会造成数据丢失
                if(l < r){
                    nums[l ++] = nums[r];
                }
                //当左边指针小于key值时，向右移动
                while(l < r && nums[l] < key){
                    l ++;
                }
                //满足条件的情况下，将左指针内容填到刚刚右边指针位置，填入后，右边指针向左移动
                //右边指针在前一次满足条件时给了左边，所以也不会造成数据丢失
                if(l < r){
                    nums[r --] = nums[l];
                }
            }
            nums[l] = key;
            //分治
            quick(nums,left,l - 1);
            quick(nums,r + 1,right);
        }
    }

    /*
     * 计数排序
     * 不稳定
     * 时间复杂度为：O(n + k)
     * k为数组中最大数字减去最小数字加1
     * 排序速度受取值范围影响，且只适用于数字大于等于0时
     * @param nums
     *       传入数组
     * */
    public static void countSort(int[] nums){
        int min = nums[0],max = nums[0];
        //找出最大值和最小值
        for(int i : nums){
            if(i > max) {
                max = i;
            }
            if(i < min){
                min = i;
            }
        }
        //初始化一个数组，用来存放每个数值出现次数，为了节省空间和时间，这边用最大值减去最小值取长度
        int[] bucket = new int[max - min + 1];
        for(int i : nums){
            //进行统计，减去最小值后期可以加回来，本身是用原数组值当场新数组的下表，为了节省空间
            bucket[i - min] ++;
        }
        //numIndex用来记原数组的下表，bucketIndex用来及新数组下表
        for(int numIndex = 0,bucketIndex = 0;bucketIndex < bucket.length;){
            //如果等于0就说明原数组中没有这个数字，直接跳过
            if(bucket[bucketIndex] != 0){
                //bucketIndex + min是为了还原之前减掉的，
                nums[numIndex ++] = bucketIndex + min;
                bucket[bucketIndex] --;
            }else {
                bucketIndex ++;
            }
        }
    }
}
