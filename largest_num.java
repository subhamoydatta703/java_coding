import java.util.*;

public class largest_num {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number 1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the number 2: ");
        int num2 = sc.nextInt();
        // System.out.println();
        System.out.print("Enter the number 3: ");
        int num3 = sc.nextInt();
        if(num1==num2 && num2==num3){
            System.out.println("All numbers are equal");
            sc.close();
            return;
        }
        if(num1>num2 && num1>num3){
            System.out.println(num1+" is greater");
        }else if(num2>num1 && num2>num3){
            System.out.println(num2+" is greater");
        }else{
            System.out.print(num3+" is greater");
        }
        sc.close();
    }
    
}
