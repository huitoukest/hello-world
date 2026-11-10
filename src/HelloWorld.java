public class HelloWorld {

    static String greeting() {
        return "Hello, World!";
    }

    static String suffix() {
        return "";
    }

    public static void main(String[] args) {
        System.out.println(greeting() + suffix());
    }
}
