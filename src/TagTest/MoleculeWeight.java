package TagTest;

/*
Question 2:
You are given an array of molecule weights 1 7 8 9 4 0 6 and
a corresponding array of toxicity values 3 4 5 8 2 1 6.
Given a target weight of 10, find a combination of molecule
indices such that the sum of the selected weights equals the target
and the total toxicity is minimum. Print the selected indices, the
selected weights, and the total toxicity of the chosen combination.
 */
import java.util.*;
import java.io.*;
public class MoleculeWeight {
    static int helper(String[] weight,String[] toxicity,int target,int i){
        if(target<0 || i>= weight.length) return 1000;
        if(target==0){
            return 0;
        }
        int notPick = helper(weight,toxicity,target,i+1);
        int pick = Integer.parseInt(toxicity[i]) + helper(weight,toxicity,target-Integer.parseInt(weight[i]),i+1);
        return Math.min(notPick,pick);
    }
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String[] weight = bf.readLine().split(" ");
        String[] toxicity = bf.readLine().split(" ");
        int target = Integer.parseInt(bf.readLine().trim());
        System.out.println(helper(weight,toxicity,target,0));
    }
}
