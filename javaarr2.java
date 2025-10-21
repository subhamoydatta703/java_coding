import java.util.*;

public class javaarr2 {
    public static void main(String[] Args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value you want to find: ");
        int n = sc.nextInt();
        int arr[] = { 12, 2, 3, 4 };
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == n) {
                System.out.println("Your value is find and it's index number is: " + i);
                sc.close();
                return;
            }
        }
        System.out.println("Error!! value not find");
        sc.close();
    }
    

}
