package FunctionalInterfaceAssignment;

@FunctionalInterface
interface StringPrinter {
    void print(String str);
}
public class LamdaUpperCase {
    public static void main(String[] args) {
        StringPrinter printer = str -> System.out.println(str.toUpperCase());

        printer.print("uppercase");
    }
}
