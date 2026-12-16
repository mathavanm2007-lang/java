package DailyTask;

import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter the no.of Products: ");
    int p = sc.nextInt();
    int[] prd = new int[p];
    for(int i=0;i<p;i++){
        int a=i+1;
        System.out.println("Enter the Product price " +a+":" );
        prd[i] = sc.nextInt();
    }
    int n=0;
    for(int i=0;i<p;i++){
        if(prd[i]>=500){
            n+=1;
            
        }

    }
   
    System.out.println("The products price Morethan 500 : " +n); 

        

     sc.close();   
    }
    
}
