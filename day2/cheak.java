import java.util.Scanner;
class cheak{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter a vowel :");
        char Choice=sc.next().charAt(0);
        switch(Choice){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("It is a vowel");
                break;
            default:
                System.out.println("It is consonant");
                break;
        }
    }
}