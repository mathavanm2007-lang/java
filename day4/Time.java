import java.util.Scanner;
class Time{
    public static void main (String[] args){
        System.out.println("Enter the time :");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int hr=00;
        int min=00;
        
            min=a/60;
            int s=a-(min*60);
             hr=min/60;
            while(min>=59){
                min=min-60;
                min=Math.abs(min);
                
            }
            System.out.print("The time is :"+hr+":"+min+":"+s);
    }
}