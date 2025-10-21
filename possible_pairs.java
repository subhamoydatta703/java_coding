public class possible_pairs {
    public static void main(String[] args){
        int arr[]={2, 4, 6, 8, 10};
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
//                 {if(arr[i]==arr[j]||i==(i+1)||i==(i-1)){
//                     continue;
//                 }else{
    // ;               }
            System.out.print("("+arr[i]+","+arr[j]+")");}

            System.out.println();}
            int x=0;
            for(int i=x; i<arr.length; i++){
                System.out.print(arr[i]);
                x=x+1;
            }
            System.out.println();
        }
    }

