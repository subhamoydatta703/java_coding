import java.util.*;
public class income_tax {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your income: ");
        float gi = sc.nextFloat();
        float tax = 0;
        if(gi>0 && gi<=300000){
            System.out.print("No Tax");
            sc.close();
            return;
        }else if(gi>300000 && gi<=600000){
            tax = (gi*0.2f);
         }
         else if(gi>600000 && gi<1000000){
            tax = (gi*0.5f);
         }else if(gi>1000000){
            tax = gi*0.7f;
         }
        System.out.print("Your tax will be: "+tax);
        sc.close();
    }

}
