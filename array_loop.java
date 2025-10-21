
public class array_loop {
    public static  void main(String[] args){
        int arr[]={1, 2, 3, 4, 5};
        int a = arr.length;
        //System.out.println(a);
        System.out.print("The array is: ");
        for(int i=0; i<a; i++){
            System.out.print(" "+arr[i]);
        }System.out.println();
        System.out.print("The reverse array is: ");
        for(int i=a-1; i>=0; i--){
            System.out.print(" "+arr[i]);
        }
    }
    
}
