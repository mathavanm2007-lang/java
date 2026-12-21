package day7;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        String str, revString = "";
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter String: ");
        str = sc.nextLine();

        for (int i = str.length() - 1; i >= 0; i--) {
            revString = revString + str.charAt(i);
        }

        if (str.equals(revString)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sc.close();
    }
}