public class check_datatype_java {
    static void checkType(int value) {
        System.out.println(value + " is an int");
    }

    static void checkType(double value) {
        System.out.println(value + " is a double");
    }

    static void checkType(float value) {
        System.out.println(value + " is a float");
    }

    static void checkType(char value) {
        System.out.println(value + " is a char");
    }

    static void checkType(boolean value) {
        System.out.println(value + " is a boolean");
    }
    public static void main(String[] Args){
        int val1 = 110;
        float val2 =10.20f;
        checkType(val1);       //
        checkType(val2);  
    
    }
}
