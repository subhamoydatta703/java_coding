import java.util.*;
public class myclass {
    public static void main(String[] args){
        int arr[]={7,5,8,9,3};
        Arrays.sort(arr);
       Scanner sc  = new Scanner(System.in);
       System.out.print("Enter the nth smallest number to find: ");
       int x = sc.nextInt();
       if(x<1 || x>5){
       System.err.println("Error");
       return;
       }
       System.out.println(arr[x-1]);
    //    for(int i=0; i<arr.length; i++){
    //     System.out.print(arr[i] + " ");
    //    }
       
    }
    
}
