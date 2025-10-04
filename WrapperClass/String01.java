package WrapperClass;

public class String01 {
    public static void main(String[] args) {
        final char value[] = {'a', 'b', 'c'};
        // final char[] value = {'a', 'b', 'c'};
        value[0] = 'H';
        char[] v2 = {'t', 'o', 'm'};
        //value = v2; //The final local variable value cannot be assigned. It must be blank and not using a compound assignment
    }
}
