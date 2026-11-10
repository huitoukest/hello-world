public class HelloWorld {

    static String greeting() {
        return "Hello from b1!";
    }

    static String suffix() {
        return " (b1)";
    }

    public static void main(String[] args) {
        System.out.println(greeting() + suffix());
    }
}
