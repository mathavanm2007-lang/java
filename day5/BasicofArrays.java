import java.util.Arrays;
import java.util.Scanner;
public class BasicofArrays{
    public static void main(string[] args){
        int[] nums = new int[5];
        int i=0;
        int j=1;
        Scanner sc=new Scanner(System.in); 

        System.out.println("Enter the Array nums "+i=0);



        for(int i = 0;i<nums.length;i++){
            for(int j=i+1;nums.length;j++){
                if(!(nums[i] < nums[j])){
                    nums[j]= nums[i];
                }
            }
        }

    }
}