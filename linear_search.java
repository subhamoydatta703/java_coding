
public class linear_search {
    public static int fnd(int arr[], int key){
       
        // for(int i=0; i<arr.length; i++){
        //     System.out.print(arr[i]+" ");
        // }System.out.println();
   
     for(int i=0; i<arr.length; i++){
            if(arr[i]==key){
                return i;
            }
        } return -1;
    }
    public static void main(String[] args){
        int arr[]={10, 100, 30, 90, 50};
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");}
        System.out.println();
        // System.out.print("Enter the value you want to search in the array: ");
        // int key = sc.nextInt();
        int max = arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max=arr[i];
               }
            }
            System.out.println(max);
        // int s = fnd(arr, key);
        //         System.out.print(s);
            
        
    }
}

