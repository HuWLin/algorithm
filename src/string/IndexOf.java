package string;

/**
 * 这个类时一个模拟indexOf功能
 * @author HuWLin
 * */
public class IndexOf {
    /*
     * KMP算法
     * 时间复杂度为O(m + n)
     * @param haystack
     *        被匹配字符串
     * @param needle
     *        匹配字符串
     * @return
     *        返回匹配字符串所在被匹配字符串位置
     * */
    public static int kmp(String haystack, String needle){
        int m = haystack.length(),n = needle.length();
        if(n == 0){
            return 0;
        }
        int[] same = new int[n];
        for(int i = 1,sameCount = 0;i < n;i ++){
            while(sameCount > 0 && needle.charAt(i) != needle.charAt(sameCount)){
                sameCount = same[sameCount - 1];
            }
            if(needle.charAt(i) == needle.charAt(sameCount)){
                sameCount ++;
            }
            same[i] = sameCount;
        }
        for(int i = 0,sameCount = 0;i < m;i ++){
            while(sameCount > 0 && haystack.charAt(i) != needle.charAt(sameCount)){
                sameCount = same[sameCount - 1];
            }
            if(haystack.charAt(i) == needle.charAt(sameCount)){
                sameCount ++;
            }
            if(sameCount == n){
                return i - n + 1;
            }
        }
        return -1;

    }
}
