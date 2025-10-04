package Algo;

public class InvertString {
    // new StringBuilder
    public static void main(String[] args) {
        InvertString is = new InvertString();
        System.out.println(is.invertString("etr"));
    }
    public String invertString(String str) {
        StringBuilder stb = new StringBuilder(str);
        String reversed = stb.reverse().toString();
        return reversed;
    }
}
