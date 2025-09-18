//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void  isPalindrome(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        if (str.equals(reversed)) {
            System.out.println("it is a palindrome (true).");
        } else {
            System.out.println("Not a palindrome (false). ");

        }
    }
    public static void main(String[] args) {

        isPalindrome("madam");
    }
}