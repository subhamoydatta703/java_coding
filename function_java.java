public class function_java {

    public static int sum(int a, int b){
        return a*b;
    }
    public static int fact(int a){
        if(a==0 || a==1){
            return 1;
        }
        return a*fact(a-1);
    }
    public static int bin(int x, int y){
        int a = fact(x)/fact(x-y);
        int b = a/fact(y);
        return b;
    
    }
    public static void main(String[] args){
        int x=8, y=4;
        // System.out.print(sum(x, y));
        // System.out.print(fact(4));
        int p = fact(x)/fact(x-y);
        int c = p/fact(4);
        System.out.println(p);
        System.out.println(c);
        int d = bin(x, y);
        System.out.println(d);

    }
}
