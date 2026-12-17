package TagTest;
/*

226. Distinct Numbers in Each Subarray
Given an integer array nums and an integer k, construct an array ans of size n-k+1 where ans[i] represents the number of distinct numbers in the subarray nums[i:i+k-1] = [nums[i], nums[i+1], ..., nums[i+k-1]].

Return the array ans.

Example 1:
Input: nums = [1,2,3,2,2,1,3], k = 3

Output: [3,2,2,2,3]

Explanation: The number of distinct elements in each subarray goes as follows:

- nums[0:2] = [1,2,3] so ans[0] = 3

- nums[1:3] = [2,3,2] so ans[1] = 2

- nums[2:4] = [3,2,2] so ans[2] = 2

- nums[3:5] = [2,2,1] so ans[3] = 2

- nums[4:6] = [2,1,3] so ans[4] = 3
 */
import java.util.*;
import java.io.*;
public class DistinctNumbersInEachSubarray {
    public static void main(String[] args) throws Exception{
        BufferedReader bf =new BufferedReader(new InputStreamReader(System.in));
        String[] nums = bf.readLine().split(",");
        int k = Integer.parseInt(bf.readLine().trim());
        Map<String,Integer> map = new HashMap<>();
        int[] freq = new int[nums.length-k+1];
        for(int i=0;i<k;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int i = 0;
        freq[i++] = map.size();
        int l = 0, r = k;
        while(r<nums.length){
            if(map.containsKey(nums[l])){
                int value = map.get(nums[l]);
                if(value==1) map.remove(nums[l]);
            }
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            freq[i++] = map.size();
            l++;
            r++;
        }
        System.out.println(Arrays.toString(freq));
    }
}
