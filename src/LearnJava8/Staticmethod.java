package LearnJava8;

interface Aa{
    static void sayHello() {
        System.out.println("A says Hello");
    }
    default void late() {
        System.out.println("B says Hello");
    }
}

public class Staticmethod implements Aa {
    public static void main(String[] args) {
        Staticmethod method = new Staticmethod();
        // method.sayHello();
        // Staticmethod.sayHello();
        Aa.sayHello();
        method.late();
    }
}
