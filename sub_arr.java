public class sub_arr {
    public static void subarr(int arr[]) {
        
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }
    public static void submax(int arr[]) {
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {  // starting index
            for (int j = i; j < arr.length; j++) {  // ending index
                int currentSum = 0;

                for (int k = i; k <= j; k++) {  // loop to calculate sum of subarray [i to j]
                    currentSum += arr[k];
                }
                System.out.println(currentSum);
                if (currentSum > maxSum) {
                    maxSum = currentSum;  // update maximum if needed
                }
            }
        }System.out.println();
        System.out.println(maxSum);
    }
    public static void main(String[] args){
        int ar[]={1, 2, 3, 4, 5};
       int ar2[]= new int[5];
       for(int i=0; i<ar.length; i++){
        for(int j=i; j<ar.length; j++){
            ar2[i]=ar[j];
        }
       }

    }
}
