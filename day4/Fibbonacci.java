import java.util.Scanner;
public class Fibbonacci{
    static void fb(int s,int e){
         int a=-1;
        int b=1;
        for(int i=s;i<=e;i++){
            int c=a+b;
            System.out.print(c + " ");
            a=b;
            b=c;
        }

    }
    public static void main(String[] args){
        System.out.println("Enter the Start Number :");
        Scanner sc=new Scanner(System.in);
        int s=sc.nextInt();
        System.out.println("Enter the End Number :");
        int e=sc.nextInt();
        fb(s,e);
        
    }

}