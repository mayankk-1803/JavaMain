package Functions;

public class Types {
    public static void main(String[] args){
        // Functions in Java
        greet();
        greet("John");
        int sum = add(5, 10);
        System.out.println("Sum: " + sum);
        int number = getNumber();
        System.out.println("Number: " + number);
    }


    // No Ip, No Op
    static void greet(){
        System.out.println("Hello World");
        return;
    }

    // Ip, No Op
    static void greet( String name) {
        System.out.println("Hello " + name);
        return;
    }

    // Ip, Op
    static int add(int a, int b){
        return a + b;
    }

    // No Ip, Op
    static int getNumber(){
        return 10;
    }
}
