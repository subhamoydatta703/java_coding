public class PrecJava {
    public static int reverseNumber(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n = n / 10;
        }
        return rev;
    }
    public static int sum(int n){
        return n+sum(n-1);
    }
    public static int numsum(int n){
        int s=0;
        while(n>0){
            s = s+(n%10);
            n=n/10;
        }return s;
    }

    public static void main(String[] args) {
        int n = 596;
        int su = numsum(n);
        System.out.println(su);
        }
    }

