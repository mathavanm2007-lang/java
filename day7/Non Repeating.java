public class Non Repeating {
    public static void main(String[] args) {
    String str = "orange";
    System.out.println("Non-repeating characters:");
     for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (str.indexOf(ch) == str.lastIndexOf(ch)) {
                System.out.print(ch + " ");
            }
        }
    }
}