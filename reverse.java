import java.util.*;

public class reverse {
    String rev(String str) {
        int l = (str.length()) - 1;
        if (l == 0) {
            return String.valueOf(str.charAt(0));
        } else {
            return String.valueOf(str.charAt(l)) + rev(str.substring(0, l));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the string");
        reverse obj = new reverse();
        System.out.print("Reversed String=" + obj.rev(sc.nextLine()));
    }
}
