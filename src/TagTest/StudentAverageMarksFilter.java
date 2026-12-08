package TagTest;

/*

4. Student Average Marks Filter (Easy – 30 Mins)

• Problem. Given N students and M subjects, followed by N lines of M space-separated integers representing marks, count how many students have an average score strictly greater than 50.
• Key Concept. 2D array/loop traversal and basic floating-point/integer division
 */

import java.io.*;
import java.util.*;
public class StudentAverageMarksFilter {
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String[] dimention = bf.readLine().split(" ");
        int N = Integer.parseInt(dimention[0]);
        int M = Integer.parseInt(dimention[1]);
        int count = 0;
        int[][] matrix = new int[N][M];
        for(int i=0;i<N;i++){
            String[] subjects = bf.readLine().split(" ");
            float avg = 0;
            for(int j=0;j<M;j++){
                matrix[i][j] = Integer.parseInt(subjects[j]);
                avg += matrix[i][j];
            }
            avg /=2;
            if(avg>50){
                count++;
            }
        }
        System.out.print(count);
    }
}
