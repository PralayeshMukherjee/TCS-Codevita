package TagTest;

/*
Selection of MPCS exams include a fitness test which is conducted on ground. There will be a batch of 3 trainees, appearing for running test in track for 3 rounds. You need to record their oxygen level after every round. After trainee are finished with all rounds, calculate for each trainee his average oxygen level over the 3 rounds and select one with highest oxygen level as the most fit trainee. If more than one trainee attains the same highest average level, they all need to be selected.

Display the most fit trainee (or trainees) and the highest average oxygen level.

Note:

The oxygen value entered should not be accepted if it is not in the range between 1 and 100.
If the calculated maximum average oxygen value of trainees is below 70 then declare the trainees as unfit with meaningful message as “All trainees are unfit.
Average Oxygen Values should be rounded.
Example 1:
INPUT VALUES
95
92
95
92
90
92
90
92
90

OUTPUT VALUES
Trainee Number : 1
Trainee Number : 3

Note:
Input should be 9 integer values representing oxygen levels entered in order as

Round 1

Oxygen value of trainee 1
Oxygen value of trainee 2
Oxygen value of trainee 3
Round 2

Oxygen value of trainee 1
Oxygen value of trainee 2
Oxygen value of trainee 3
Round 3

Oxygen value of trainee 1
Oxygen value of trainee 2
Oxygen value of trainee 3
Output must be in given format as in above example. For any wrong input final output should display “INVALID INPUT”
*/
import java.util.*;
import java.io.*;
public class OxygenFittness {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int[][] values = new int[3][3];
        int[] avg = new int[3];
        int flag = 0, maxi = 0, maxI = 0;
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                values[i][j] = sc.nextInt();
                if(values[i][j]<0 || values[i][j]>100) values[i][j] = 0;
                avg[i] += values[i][j];
            }
            avg[i] /= 3;
            if(maxi<avg[i]){
                maxi = avg[i];
                maxI = i+1;
            }
            if(avg[i]<70) flag++;
        }
        if(flag==3){
            System.out.println("All trainees are unfit.");
        }else{
            System.out.println("Trainee Number: "+maxI);
            System.out.println("Highest Average: "+maxi);
        }
    }
}
