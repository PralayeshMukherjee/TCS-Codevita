package TagTest;

/*
2. Prime Factorization in Increasing Order (Easy — 30 Mins)

• Problem: Framed around a logistics or packaging scenario, the core task is to take a positive integer N and print all of its prime factors in increasing order.
• Approach: Divide N by 2 repeatedly while even, then loop odd numbers i from 3 up to \(\sqrt{N}\). If N > 2 at the end, print N as well.
*/
import java.io.*;
import java.util.*;
public class PrimeFactorization {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(bf.readLine().trim());
        while(N%2==0){
            System.out.print(2+" ");
            N/=2;
        }
        for(int i=3;i*i<=N;i++){
            while(N%i==0){
                System.out.print(i+" ");
                N/=i;
            }
        }
        if(N>1) System.out.print(N);
    }
}
