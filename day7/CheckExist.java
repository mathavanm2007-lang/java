package day7;

public class CheckExist {
    public static void main(String[] args) {
        String str;
        char ch;
        System.out.println("Enter Your Word");
        Scanner sc =new Scanner(System.in);
        str =sc.nextline();
        ch=sc.next().charAt(0);
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==ch){
                System.out.println("Found");
            }else{
                System.err.println("Not Found");
            }

            }

        }
    }
    
              



     