import java.util.Scanner;
class Checker{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter the no divided by 5 and 7 :");
        int a=sc.nextInt();
        if(a%5 == 0){
            if(a%7 == 0){
                System.out.println("it is divided by both 7 and 5");

            }else{
                System.out.println("it is divided by 5");
            }
        }else if(a%7 == 0){
            System.out.println("it is divided by 7");
        }else{
            System.out.println("it is not divided by 5 and 7");
        }
        }
        }