package LearnJava8;

public class LearnLambdaBasics {
    public static void main(String[] args) {
        Runnable greet = () -> System.out.printf("Hello and welcome!");

        greet.run();
    }
}
