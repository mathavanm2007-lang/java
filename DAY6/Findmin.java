import java.util.Scanner;

public class Findmin {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the Matrix (n*m): ");
    int n=sc.nextInt();
    int m=sc.nextInt();
    int m1[][]=new int[n][m];
    
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print("Enter the matrix 1 ("+i+"X"+j+"):");
            m1[i][j]=sc.nextInt();
        }
        System.out.println();
    }
    int num=m1[0][0];
for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){  
            if(num>=m1[i][j]){
                num=m1[i][j];
            }
            
        }
    }
    System.out.print("The max no : "+num);
sc.close();
}
}