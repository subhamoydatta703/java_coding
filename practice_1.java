import java.util.*;

public class practice_1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your total marks: ");
        int marks1 = sc.nextInt();
        // System.out.println();
        if(marks1>=35 && marks1<=100){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }
        sc.close();
        int n =1;
    for(int i =1; i<=5; i++){
        for(int j =1; j<=i; j++){
            System.out.print(n+" ");
            n++;
        }System.out.println();
        }
    for(int i =5; i>=1; i--){
        for(int j =5; j>=1; j--){
            if(i==3 || j == 1){
            System.out.print("*");}
            else
         {
                System.out.print(" ");
                
            }
            n++;
        }System.out.println();
        }
    }
    // int n =5;
    // System.out.println(2&0);
    // System.out.println(Integer.toBinaryString(n));
    
}
    

