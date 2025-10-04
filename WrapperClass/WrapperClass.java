package WrapperClass;

public class WrapperClass {
    public static void main(String[] args) {
        // String str1 = "哈";
        // byte[] bytes = str1.getBytes(); // 默认Unicode编码，汉字2，英文
        // int byteCount = bytes.length;
        // System.out.println(byteCount); // 3

        // String str2 = "哈";
        // bytes = str2.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        // byteCount = bytes.length;
        // System.out.println(byteCount); // 3

        // 现在体会到函数的重要性了吧？不用函数就是一次次重复相同的代码，测一下Unicode下的字符占用字节数，要重复一次。测一下UTF-8下的字符占用字节数，又要重复一次。
        WrapperClass wc1 = new WrapperClass();
        wc1.printNumberofCharacters_default("a"); // 1
        wc1.printNumberofCharacters_default("汗"); // 2
        wc1.printNumberofCharacters_default("1"); // 1
        wc1.printNumberofCharacters_default("-"); // 1
        wc1.printNumberofCharacters_UTF8("a"); // 1
        wc1.printNumberofCharacters_UTF8("汗"); // 3
        wc1.printNumberofCharacters_UTF8("1"); // 1
        wc1.printNumberofCharacters_UTF8("-"); // 1
     
    }
    // 编码格式为Unicode，输入字符，输出占用字符数
    public void printNumberofCharacters_default(String instr) {
        byte[] bytes = instr.getBytes();
        int byteCount = bytes.length;
        System.out.println(byteCount);
    }

    // 编码格式为UTF-8，输入字符，输出占用字符数
    public void printNumberofCharacters_UTF8(String instr) {
        byte[] bytes = instr.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        int byteCount = bytes.length;
        System.out.println(byteCount);
    }
}
