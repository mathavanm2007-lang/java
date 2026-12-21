package day7;

import java.util.Scanner;

public class VowelCount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str ;
        System.err.println("Enter your name");
        str =sc.next();
        int count = 0;
        String lowerStr = str.toLowerCase();
        for (int i = 0; i < lowerStr.length(); i++) {
            char ch = lowerStr.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        
        System.out.println("Number of vowels: " + count);
        sc.close();


    }
}
