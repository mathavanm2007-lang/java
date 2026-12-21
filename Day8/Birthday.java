// package Day8;

import java.util.Scanner;

public class Birthday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=199,sum=0,digit;
        while(n>0){
            digit=n%10;
            sum=sum+digit;
            n=n/10;

        }
        while(sum>9){
            n=sum;
            sum=0;
            while(n>0){
                digit=n%10;
                sum=sum+digit;
                n=n/10;
            }
        }
        if(sum == 1)
            System.out.println("1 Unlucky Birthday");
        else
            System.out.println("lucky Birthday");
            }
        }
    

