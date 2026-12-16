import java.util.Scanner;

public class Division {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the Matrix (n*m): ");
    int n=sc.nextInt();
    int m=sc.nextInt();
    int m1[][]=new int[n][m];
    int m2[][]=new int[n][m];
    float div[][]=new float[n][m];
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print("Enter the matrix 1 ("+i+"X"+j+"):");
            m1[i][j]=sc.nextInt();
        }
        System.out.println();
    }for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print("Enter the matrix 2 ("+i+"X"+j+"):");
            m2[i][j]=sc.nextInt();
        }
    }
for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            div[i][j]= m1[i][j]/ m2[i][j];
            
        }
    }
    System.out.println("the divided matrix :");
    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            System.out.print(div[i][j] +" ");
            
        }
        System.out.println();
    }
    sc.close();
}}
