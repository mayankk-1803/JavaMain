package Functions;

public class functionOverloading {
    public static void main(String[] args){

        int x = sum(3,5);
        System.out.println("Sum of 2 numbers: " + x);

        int y = sum(3,5,7);
        System.out.println("Sum of 3 numbers: " + y);

    }


    static int sum(int a, int b){
        return a + b;
    }

    static int sum(int a, int b, int c){
        return a + b + c;
    }

    static int sum(double a, double b){
        return (int)(a + b);
    }
}
