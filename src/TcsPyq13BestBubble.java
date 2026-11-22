/*
1. BestBubble
Topic: Sorting

You are given an array of integers.

You need to determine the minimum number of swaps required to sort the array in:
- ascending order
- descending order
The answer is the smaller number of swaps.

The problem is based on the number of swaps that would be required by bubble-sort-style ordering.
Example
Input:
5
4 5 3 2 1

Output:
1

Explanation:
Ascending: 4 5 3 2 1 → requires more swaps
Descending: 5 4 3 2 1 → requires only 1 swap

So answer = 1.

Constraints include:
1 <= N < 1000
1 <= A[i] < 1000

The public archive gives the same formulation and examples. GitHub

Main technique: Inversion counting / Merge Sort.
 */
import java.util.*;
import java.io.*;
public class TcsPyq13BestBubble {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(bf.readLine().trim());
        String[] inputs = bf.readLine().split(" ");
        int asendingCount = 0,desendingCount=0;
        for(int i=0;i<N;i++){
            for(int j=i+1;j<N;j++){
                if(Integer.parseInt(inputs[i])>Integer.parseInt(inputs[j])){
                    asendingCount++;
                }
            }
        }
        for(int i=0;i<N;i++){
            for(int j=i+1;j<N;j++){
                if(Integer.parseInt(inputs[i])<Integer.parseInt(inputs[j])){
                    desendingCount++;
                }
            }
        }
        if(asendingCount>desendingCount){
            System.out.print(desendingCount);
        }else{
            System.out.print(asendingCount);
        }
    }
}
