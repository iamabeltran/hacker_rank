import java.util.*;

public class Solution {

    public static int buscar(long[] nums, long target) {
        int left=0;
        int rigth = nums.length;
        while (lo<=rigth) {
            int mid = lo + (hi-lo)/2;
            if(nums[mid]==target) return mid;

            if(nums[left]<=nums[mid]){
                boolean isInLeft = (nums[left]<=target && target < nums[mid]);
                if(isInLeft==true){
                    rigth = mid-1;
                }else{
                    left = mid+1;
                }
            }else{
                boolean isInRight = (nums[mid]<target && target <= nums[rigth]);
                if(isInRight==true){
                    left=mid+1;
                }else rigth=mid-1;
            }
        }

        return -1;
    }
}