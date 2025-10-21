import java.util.*;
public class assign_arry {
    public static boolean Duplicate(int arr[]){
        // int count=0;
        Arrays.sort(arr);
        for(int i=0; i<arr.length-1; i++){ //4-1=3
            if(arr[i]==arr[i+1]){
                return true;
            }
        }return false;
    }

    public static int find(int arr[], int t){
        int start=0, end=arr.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(t==arr[mid]){
                return mid;
            }else if(t<arr[mid]){
                end=mid-1;
            }else{
                start=mid+1;
            }
        } return -1;
    }

public static void SumZero(int arr[]){
    Arrays.sort(arr);
    int n=arr.length;
    for(int i=0; i<n; i++){
        int lt=i+1, rt=n-1;
        while(lt<rt){
            int sum = arr[i] + arr[lt] + arr[rt];
        if(sum == 0) {
            // valid triplet found
            System.out.println(arr[i] + ", " + arr[lt] + ", " + arr[rt]);
            lt++; rt--;
        }  else if(sum < 0) {
            lt++;
        } else {
            rt--;
        }
    }

        }
    }

    public static void inSort(int arr[]){
        int n=arr.length;
        for(int i=1; i<n; i++){
            int curr=arr[i], prev=i-1;

            while(prev>=0 && arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;}
        
        for(int i=0; i<n; i++){
            System.out.print(arr[i]);
        }
    }

    public static int BubSort(int arr[]){
        int n=arr.length;
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }}
            for(int i=0; i<n;){
                return arr[i];
            }
             return -1 ;}
     
             public static void Ssort(int arr[]){
                int n=arr.length;
                for(int i=0; i<n-1;i++){
                    int si=i;
                    for(int j=i+1; j<n; j++){
                        if(arr[j]<arr[si]){
                            si=j;
                        }
                    }int temp=arr[si];
                    arr[si]=arr[i];
                    arr[i]=temp;
                }
             }
        

    public static void main(String[] args){
        int num[]={1,3,2,1,5,9,3};
        // int buy= Integer.MAX_VALUE, maxprofit =0;
        // for(int i=0; i<num.length; i++){
        //     if(buy<num[i]){
        //         int profit=num[i]-buy;
        //         maxprofit=Math.max(maxprofit, profit);

        //     }else{
        //         buy=num[i];
        //     }
        // }
        // System.out.print(BubSort(num));
        inSort(num);


    }
}
