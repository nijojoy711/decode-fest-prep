import java.util.*;

public class sumo {
    public static void main(String[] args) {
        sumo obj = new sumo();
        obj.display();
    }

    int calc(int a) {
        if (a == 0)
            return 0;
        else {
            return a % 10 + calc(a / 10);
        }
    }

    void display() {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the number");
        int n = sc.nextInt();
        if (n < 10) {
            System.out.println("Number have only one digit");
            System.exit(0);
        }
        System.err.println("The sum of digits=" + calc(n));
    }
}
