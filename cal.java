import java.util.*;

public class cal {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 numbers(First number should be greater than the secondd number): ");
        System.out.printf("Enter the first number: ");
        float num1 = sc.nextFloat();
        System.out.printf("Enter the operator(+, -, *, /): ");
        char op = sc.next().charAt(0);
        System.out.printf("Enter the second number: ");
        float num2 = sc.nextFloat();
        switch(op){
            case '+':
            System.out.print(num1+num2);
            break;
            case '-':
            System.out.print(num1-num2);
            break;
            case'*':
            System.out.print(num1*num2);
            break;
            case '/':
            System.out.print(num1/num2);
            break;
            default:
            System.out.print("Error");
        }sc.close();
    }
}
