// import java.util.*;
public class pattern {
    public static void pat(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++){
                System.out.print("*");
            }System.out.println();
        } 
    }
    public static void main(String[] args){
        // for(int l = 1; l<5; l++){
        //     for(int s=1; s<=l; s++){
        //         System.out.print("*");
        //     }System.out.println();
        // }
        // for(int l = 1; l<5; l++){
        //     for(int s=4; s>=1; s--){
        //         System.out.print("*");
        //     }System.out.println();
        // }
        int n = 4;
    //     for(int l = 1; l<=n; l++){
    //         for(int s=1; s<=n-l+1; s++){
    //             System.out.print("*");
    //         }System.out.println();
    //     }
    // //    int n =4;
    //    for(int i=1; i<=4; i++){
    //     for(int j=1; j<=i; j++){
    //         System.out.print(j);
    //     }System.out.println();
    //    }
    // char ch = 'A';
    //    for(int i=1; i<=4; i++){
    //     for(int j=1; j<=i; j++){
    //         System.out.print(ch);
    //         ch = (char) (ch+1);
    //         ch++;
    //     }System.out.println();
    //    }
    // int a =1;
    // for(int i=1; i<=5; i++){
    //     for(int j=5; j>i; j--){
            
    //             System.out.print(" i: "+ i + ", j: "+ j+", ");
               
    //            }System.out.println();
                
        
    //     }System.out.println();
    // for(int i=1; i<=5; i++){
    //     for(int j=1; j<=5-i+1; j++){
            
    //             System.out.print("*");
               
    //            }System.out.println();
                
        
    //     }System.out.println();
  
    // for(int i=1; i<=n; i++){
    //     for(int j=1; j<=n-i; j++){
    //         System.out.print(" ");
    //     }
    //     for(int j=1; j<=n; j++){
    //         System.out.print("*");
    //     }System.out.println();
    // }         
    // pat(n);   
    // for(int i=1; i<=4; i++){
    //     for(int k=1; k<=n-i; k++){
    //         System.out.print(" ");}
            
    //         for(int j=1; j<=i; j++){
    //             System.out.print("*");}
    //             System.err.println();
    //             for(int j =1; j<=i-1; j++){
    //                 System.out.print(" ");
    //             }
    //             for(int j=1; j<=n-i+1; j++){
    //                 System.out.print("*");}
        
                
    //     System.out.println();
    // }
    // for(int i=1; i<=n; i++){
    //     for(int j=1; j<=i; j++){
    //         System.out.print("*");
    //     }for(int j=1; j<=2*(n-i); j++){
    //         System.out.print(" ");}
    //         for(int j=1; j<=i; j++){
    //             System.out.print("*");}
    //             System.out.println();
    //       }
    // for(int i=n; i>=1; i--){
    //     for(int j=1; j<=i; j++){
    //         System.out.print("*");
    //     }for(int j=1; j<=2*(n-i); j++){
    //         System.out.print(" ");}
    //         for(int j=1; j<=i; j++){
    //             System.out.print("*");}
    //             System.out.println();
    //       }
    for(int i=1; i<=n; i++){
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }for(int j=1; j<=((2*i)-1); j++){
            System.out.print("*");
        }
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }System.out.println();
    }
    for(int i=n; i>=1; i--){
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }for(int j=1; j<=((2*i)-1); j++){
            System.out.print("*");
        }
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }System.out.println();
    }
        
        }
    }
    

