import java.util.*;

public class matrix_question {
    public static void main(String[] args){
    // int arr[][] ={{1,2,3},{4,5,6},{7,8,9}};
    // int pdig=0, sdig=0;                   //time complexity O(n^2)
    // for(int i=0; i<arr.length; i++){
    //     pdig=pdig+arr[i][i];
    //     for(int j=0; j<arr[0].length; j++){

    //         if(i+j==arr.length-1){
    //             sdig=sdig+arr[i][j];
    //         }
    //         // if(i==j){
    //         //     pdig=pdig+arr[i][j];
    //         // }
            
    //         //  if((i+j==arr.length-1)){
    //         //     //   System.out.println(arr[i][j]);

    //         //     sdig=sdig+arr[i][j];

    //         // }
    //     }}System.out.println(pdig+", "+sdig);}

        // int arr[][] ={{1,2,3},{4,5,6},{7,8,9}}, n= arr.length;    //optimnized version; time complexity O(n)
        // int pdig=0, sdig=0;
        // for(int i=0; i<n; i++){
        //     pdig=pdig+arr[i][i];
        //     sdig+=arr[i][n-i-1];
        //     }System.out.println(pdig+", "+sdig);}
    
        
        int arr[][]={{10,20,30,40},{15,25,35,40},{22,32,42,47},{29,39,49,52}}, n=arr.length, x=arr[0].length;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the element you uant to find: ");
            int key = sc.nextInt();
            for(int i=0; i<n; i++){
                for(int j=0; j<x; j++){
                    if(arr[i][j]==key){
                        System.out.println(i+", "+j);
                    }
                }
            }
        }
    
    }}
        
    


