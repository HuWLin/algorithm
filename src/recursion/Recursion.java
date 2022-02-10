package recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author HuWLin
 * */
public class Recursion {
    /*
    * 力扣46. 全排列
    * 给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。
    * 使用回溯法backtrack
    *
    * @param nums 传入数组
    * @return
    * */
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        List<Integer> list = new ArrayList<>();
        for(int i : nums){
            list.add(i);
        }
        backtrack(res,list,0,list.size());
        return res;

    }
    /*
    * 此处递归回溯
    *
    * @param res 最终结果列表
    * @param list 临时出粗当前排列数组
    * @param index 控制当前交换的位置
    * @param n 临时储存列表的长度
    * */
    private void backtrack(List<List<Integer>> res,List<Integer> list,int index,int n){
        if(index == n){
            res.add(new ArrayList<>(list));
        }

        for(int i = index;i < n;i ++){
            //交换第i个和第index个，第一遍时自己交换自己相当于没有交换
            Collections.swap(list,i,index);
            //进行回溯（递归）
            backtrack(res,list,index + 1,n);
            //撤销操作，也就是还原，防止队之后造成影响
            Collections.swap(list,i,index);
        }
    }
}
