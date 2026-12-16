import java.util.Scanner;
public class GCD{
    public static int findGcd(int a,int b){
         int gcd=0;
        int min=Math.min(a,b);

         for(int i=1;i<=min;i++){
            if(a % i==0 && b % i==0){
                gcd=i;
            }
        }
        return gcd;
    }
    public static void main(String[] args){
        System.out.println("Enter the A Number :");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println("Enter the B Number :");
        int b=sc.nextInt();
    
       

        System.out.print("GCD is "+findGcd(a,b));
    }
}
