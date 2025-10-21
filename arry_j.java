
public class arry_j {
//     public static void main(String[] args){
//         int arr[]={1,2,3,4,5,6}, s = arr.length, max = arr[0];
//         for(int i=0; i<s; i++){
//            int sum =0;
//             for(int j =i; j<s; j++){
//                 sum = sum+arr[j];
            
//             if(max<sum){
//                 max = sum;
                
//             }
//         }
//     } System.out.println(max);
// }
// // }
//     public static void main(String[] args){
//         int arr[]={1,2,3,4,5,6}, s = arr.length, max = arr[0], curr = arr[0];
//         for(int i=1; i<s; i++){
//            curr=Math.max(arr[i], curr+arr[i]);
//            max=Math.max(max, curr);


//     } System.out.println(max);
// }
// }

//     public static void main(String[] args) {
//         int arr[] = {1, 2, 3, 4, 5, 6};
//         int s = arr.length;
//         int lt[] = new int[s]; // left max
//         int rt[] = new int[s]; // right max

//         // Fill lt[]
//         lt[0] = arr[0];
//         for (int i = 1; i < s; i++) {
//             lt[i] = Math.max(lt[i - 1], arr[i]);
//         }

//         // Fill rt[]
//         rt[s - 1] = arr[s - 1];
//         for (int i = s - 2; i >= 0; i--) {
//             rt[i] = Math.max(rt[i + 1], arr[i]);
//         }

//         // Calculate total trapped water
//         int water = 0;
//         for (int i = 0; i < s; i++) {
//             water += Math.min(lt[i], rt[i]) - arr[i];
//         }

//         System.out.println("Total trapped water: " + water);
//     }
// }
  public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6};
        int s = arr.length;
        int lt[] = new int[s]; 
        int rt[] = new int[s];
        lt[0] = arr[0];
        for(int i=1; i<s; i++){
            lt[i]=Math.max(lt[i-1], arr[i]);
        }
        rt[s-1]=arr[s-1];
        for(int i =s-2; i>=0; i--){
            rt[i]=Math.max(rt[i+1], arr[i]);
        }
        int water = 0;
        for(int i =0; i<s; i++){
            int water1 = (Math.min(lt[i], rt[i]))- arr[i];
            water += water1;

        }
        System.out.println(water);
  }
}





