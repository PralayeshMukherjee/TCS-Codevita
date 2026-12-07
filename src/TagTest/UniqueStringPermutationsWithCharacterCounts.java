package TagTest;

/*

3. Unique String Permutations with Character Counts (Easy – 30 Mins)

• Problem. Given three integers n₁, n₂, n₃ representing the counts of characters 'a', 'b', and 'c' respectively, generate and print all unique strings of length n₁ + n₂ + n₃ formed by these characters in a specific sequence.
• Example. Input: a=1, b=0, c=1 → Output: AC CA (or lowercase depending on prompt constraints).
• Key Concept. Recursion and backtracking using a set or frequency map to avoid duplicate permutations.
*/

import java.io.*;
import java.util.*;
public class UniqueStringPermutationsWithCharacterCounts {
    static void helper(int a,int b,int c,String str,Set<String> set){
        if(a==0 && b==0 && c==0){
            set.add(str);
        }
        if(a>0){
            helper(a-1,b,c,str+"a",set);
        }
        if(b>0){
            helper(a,b-1,c,str+"b",set);
        }
        if(c>0){
            helper(a,b,c-1,str+"c",set);
        }
    }
    public static void main(String[] args) throws Exception{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String[] input = bf.readLine().split(" ");
        int n1 = Integer.parseInt(input[0]);
        int n2 = Integer.parseInt(input[1]);
        int n3 = Integer.parseInt(input[2]);
        Set<String> set = new HashSet<>();
        helper(n1,n2,n3,"",set);
        System.out.print(set);
    }
}
