public class HelloWorld {

    static String greeting() {
        return "Hello from a1!";
    }

    static String suffix() {
        return " (a2)";
    }

    public static void main(String[] args) {
        System.out.println(greeting() + suffix());
    }
}
