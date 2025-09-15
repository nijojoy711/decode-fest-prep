import java.util.*;

public class pali {
    void display() {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the number to be checked");
        int n = sc.nextInt();
        if (n == calc(n))
            System.err.println("Entered number is palindrome");
        else
            System.err.println("Entered number is not palindrome");
    }

    int calc(int a) {
        int s = 0;
        while (a > 0) {
            int d = a % 10;
            s = (s * 10) + d;
            a /= 10;
        }
        return s;
    }

    public static void main(String[] args) {
        pali obj = new pali();
        obj.display();
    }
}
