package TagTest;

import java.util.Scanner;

/*
1. Cryptic Numbers in a Range (Easy — 30 Mins)

• Problem: Given two integers L and R representing an inclusive range, print all "cryptic numbers" separated by spaces. If none exist, print -1.
• Conditions for a Cryptic Number:
	1. Divisible by 7.
	2. Not divisible by 5.
	3. Not a palindrome.
	4. Does not contain any repeated digits (e.g., 112 is invalid).
• Example: Input 10 50 → Output 14 21 28 42 49 (35 is skipped because it is divisible by 5).
*/

import java.util.*;
import java.io.*;
public class CrypticNumbers {
    static boolean isDivBy7(int n){ return (n%7==0) ? true : false;}
    static boolean isNotDiv5(int n){ return (n%5!=0)?true:false;}
    static boolean isNotPalindrome(int n){
        String str = Integer.toString(n);
        int l = 0, r=str.length()-1;
        while(l<r){
            if(str.charAt(l)!=str.charAt(r)) return true;
            l++;
            r--;
        }
        return false;
    }
    static boolean doesNotRepeated(int n){
        String str = Integer.toString(n);
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)==str.charAt(i+1)) return false;
        }
        return true;
    }
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String[] input = bf.readLine().split(" ");
        int L = Integer.parseInt(input[0]);
        int R = Integer.parseInt(input[1]);
        boolean flag = false;
        List<Integer> list = new ArrayList<>();
        for(int i=L;i<=R;i++){
            if(isDivBy7(i) && isNotDiv5(i) && isNotPalindrome(i) && doesNotRepeated(i)){
                flag = true;
                list.add(i);
            }
        }
        if(list.isEmpty()){
            System.out.print(-1);
        }else{
            for(int i=0;i<list.size()-1;i++){
                System.out.print(list.get(i)+" ");
            }
            System.out.print(list.get(list.size()-1));
        }
    }
}
