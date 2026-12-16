import java.util.Scanner;
class Prime{
    public static void main (String[] args){
        int c =0;
        System.out.println("Enter the Number :");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        for(int i=1;i<=a;i++){
            if(a%i==0){
                c ++;
            }
        }
        if(c==2){
            System.out.println(a+" Prime");
        }else{
            System.out.println(a+" Not prime");
        }
    }
    }