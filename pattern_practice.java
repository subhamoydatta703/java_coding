public class pattern_practice {
    public static void main(String[] args){
            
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
    // for(int i=1; i<=4; i++){
    //     for(int j=1; j<=5; j++){
    //         if(i==1 || i==4 || j==1 || j==5){
    //             System.out.print("*");
    //         }else{
    //             System.out.print(" ");
    //         }
    //     }System.out.println();
    // }
    // for(int i=1; i<=4; i++){
    //     for(int j=1; j<=i; j++){
    //         if(i==1 || j==5){
    //             System.out.print("*");
    //         }else{
    //             System.out.print(" ");
    //         }
    //     }System.out.println();
    // }
        // int n = 4;
        // for(int i=1; i<=n; i++){
        //     for(int j=0; j<=n-i; j++){
        //         System.out.print(" ");}
                
            
        //     for(int j=1; j<=i; j++){
        //             System.out.print("*");
        //         }
        //     System.out.println();
        // }
        // int n=1;
        // for(int i=1; i<=5; i++){
        //     for(int j=1; j<=5-i+1; j++){
        //         System.out.print(j);
        //     }System.out.println();
        // }
        for(int i=1; i<=5; i++){
            for(int j=1; j<=i; j++){
                if((i%2!=0 && j%2!=0) || (i%2==0 && j%2==0)){
                    System.out.print(1);
                }else{
                    System.out.print(0);
                }
            }System.out.println();
        }
    }
}
