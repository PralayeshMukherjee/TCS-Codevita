package TagTest;

/*
Given an integer array arr of size n,
find the length of the longest contiguous subarray whose elements add up to 0.
Return 0 if no such subarray exists.

Example 1
Input: arr = [15, -2, 2, -8, 1, 7, 10, 23]
Output: 5
Explanation: The subarray [-2, 2, -8, 1, 7] runs from index 1 to index 5. Its elements add up to 0, and it is the longest subarray with that sum.

Example 2
Input: arr = [2, 10, 4]
Output: 0
Explanation: Every element is positive, so every nonempty subarray has a positive sum.
 */
import java.util.*;
import java.io.*;
public class LargestSubarrayWithSum0 {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String[] input = bf.readLine().split(", ");
        int[] arr = new int[input.length];
        for(int i=0;i<input.length;i++){
            arr[i] = Integer.parseInt(input[i]);
        }
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int sum = 0,maxi=0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
            if(map.containsKey(sum)){
                maxi = Math.max(maxi,i-map.get(sum));
            }else{
                map.put(sum,i);
            }
        }
        System.out.println(maxi);
    }
}
