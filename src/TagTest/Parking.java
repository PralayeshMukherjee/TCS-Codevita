package TagTest;

/*
A parking lot in a mall has RxC number of parking spaces. Each parking space will either be  empty(0) or full(1). The status (0/1) of a parking space is represented as the element of the matrix. The task is to find index of the prpeinzta row(R) in the parking lot that has the most of the parking spaces full(1).

Note :
RxC- Size of the matrix
Elements of the matrix M should be only 0 or 1.

Example 1:
Input :
3   -> Value of R(row)
3    -> value of C(column)
[0 1 0 1 1 0 1 1 1] -> Elements of the array M[R][C] where each element is separated by new line.
Output :
3  -> Row 3 has maximum number of 1’s

Example 2:
input :
4 -> Value of R(row)
3 -> Value of C(column)
[0 1 0 1 1 0 1 0 1 1 1 1] -> Elements of the array M[R][C]
Output :
4  -> Row 4 has maximum number of 1’s
 */
import java.util.*;
import java.io.*;
public class Parking {
    public static void main(String[] args)throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String[] dimention = bf.readLine().split(" ");
        int[][] grid = new int[Integer.parseInt(dimention[0])][Integer.parseInt(dimention[1])];
        int maxOnes = 0, maxIndex = 0;
        for(int i=0;i<grid.length;i++){
            String[] inputs = bf.readLine().split(" ");
            int countOnes = 0;
            for(int j=0;j<inputs.length;j++){
                grid[i][j] = Integer.parseInt(inputs[j]);
                if(grid[i][j]==1) countOnes++;
            }
            if(countOnes>maxOnes){
                maxOnes = countOnes;
                maxIndex = i+1;
            }
        }
        System.out.println(maxIndex);
    }
}
