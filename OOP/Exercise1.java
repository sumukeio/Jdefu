public class Exercise1 {
    int count = 9;
    public void count1() {
        count = 10;
        System.out.println("count1=" + count);
    }
    public void count2() {
        System.out.println("count1=" + count++);
    }
    public static void main(String[] args) {
        new Exercise1().count1(); // 10，就近原则，这里访问的是局部变量count
        Exercise1 e1 = new Exercise1();
        e1.count2(); // 9，就近原则，这里访问的count是属性。后自增，先代入count=9，再自增为10
        e1.count2(); // 10，就近原则，先代入count=10，再自增为11
        System.out.println(e1.count); // 11
    }
}
