import java.util.Scanner;
class Sort{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any three no: ");
        int a =sc.nextInt();
        int b =sc.nextInt();
        int c =sc.nextInt();
        if(a>b&&a>c){
            System.out.print(a +" is the biggest number");

        }
        else if(b>a & b>c){
            System.out.print(b +" is the biggest number");

        }else{
            System.out.print(c +" is the biggest number");
        }
        
    }
}