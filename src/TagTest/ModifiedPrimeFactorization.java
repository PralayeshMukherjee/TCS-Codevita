package TagTest;

/*
Question 1:
You are given a number n
Print all the prime factors of the given number in increasing order.
Output: 2 2 3 5 5 5
 */
import java.io.*;
import java.util.*;
public class ModifiedPrimeFactorization {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n%2==0){
            System.out.print(2+" ");
            n/=2;
        }
        while(n%3==0){
            System.out.print(3+" ");
            n/=3;
        }
        for(int i=5;i*i<n;i+=2){
            while(n%i==0){
                System.out.print(i+" ");
                n /= i;
            }
        }
        if(n>2){
            System.out.print(n);
        }
    }
}
