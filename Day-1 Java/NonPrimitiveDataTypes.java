import java.util.ArrayList;
public class NonPrimitiveDataTypes {
    public static void main(String[] args) {
        String name = "Java";
        int[] numbers = {1, 2, 3};
        NonPrimitiveDataTypes obj = new NonPrimitiveDataTypes();
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Mango");
        Integer age = 20;     
        Double salary = 55000.75; 
        System.out.println("String: " + name);
        System.out.print("Array: ");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println("\nObject: " + obj);
        System.out.println("ArrayList: " + fruits);
        System.out.println("Wrapper Integer: " + age);
        System.out.println("Wrapper Double: " + salary);
    }
}
