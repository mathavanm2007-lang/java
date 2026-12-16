import java.util.Scanner;
public class LCM{
    public static void main(String[] args){
        System.out.println("Enter the A Number :");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println("Enter the B Number :");
        int b=sc.nextInt();
        int c=1,l;
        l=Math.max(a,b);
    
        for(int i=2;i<=l;i++){
            if(a % i==0 && b % i==0){
                c*=i;
            }
        }
        // if (c==1){
        //         c=a*b;
        //     }else if(a==b){
        //         c=a;

            // }
        System.out.print("LCM is "+c);
    }
}