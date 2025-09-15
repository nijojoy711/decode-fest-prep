import java.util.*;

public class maxarr {
    public static void main(String[] args) {
        maxarr obj = new maxarr();
        obj.display();
    }

    int calc(int a[]) {
        int s = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > s)
                s = a[i];
        }
        return s;
    }

    void display() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of array");
        int l = sc.nextInt();
        int arr[] = new int[l];
        System.out.println("Enter the array");
        for (int i = 0; i < l; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Maximum value in the given array is=" + calc(arr));
    }
}
