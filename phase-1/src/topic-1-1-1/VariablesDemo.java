public class VariablesDemo {
    public static void main(String[] args) {
        // Primitives types
        byte b = 127;
        short s  = 32000;
        int age = 35;
        long population = 8000000000L;
        float price = 9.99f;
        double pi = 3.14;
        boolean isActive = true;
        char grade = 'A';

        System.out.println("=== Primitive Types ===");
        System.out.println("byte:    " + b);
        System.out.println("short:   " + s);
        System.out.println("int:     " + age);
        System.out.println("long:    " + population);
        System.out.println("float:   " + price);
        System.out.println("double:  " + pi);
        System.out.println("boolean: " + isActive);
        System.out.println("char:    " + grade + " (value: " + (int)grade + ")");

        // --- String và String Pool ---
        System.out.println("\n=== String Pool ===");
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        System.out.println("s1 == s2: " + (s1 == s2));       // true (Pool)
        System.out.println("s1 == s3: " + (s1 == s3));       // false
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true

        // --- var (Java 10+) ---
        System.out.println("\n=== var inference ===");
        String city = "Hanoi";
        int count = 42;
        System.out.println(city + " has " + count + " districts");

        // --- Kích thước kiểu dữ liệu ---
        System.out.println("\n=== Type Sizes ===");
        System.out.println("int max:    " + Integer.MAX_VALUE);
        System.out.println("int min:    " + Integer.MIN_VALUE);
        System.out.println("long max:   " + Long.MAX_VALUE);
        System.out.println("double max: " + Double.MAX_VALUE);
    }
}