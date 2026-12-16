import java.util.Scanner;
import Factorial;
class Strong{
    public static void main (String[] args){
        int sum=0,original;
        System.out.println("Enter the Number :");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        original=num;
        while(original>0){
            int digit=original%10;
            Factorial fact=new Factorial();
           
            sum+=fact.factorial(digit);
            original/=10;
        }
        if(num==sum){
             System.out.println("Strong");
        }else{
             System.out.println("Not strong");
        }
        
    }
}
