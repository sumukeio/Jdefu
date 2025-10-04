package InnerClass;

public class Innerclass {
    // 静态内部类可以在外部类的静态方法中被实例化；非静态的就需要通过外部类来实例化
    static class Test {
        private String name;

        public String getName() {
            return this.name;
        }
    }

    class Test1 {
        int age;
    }

    public static void main(String[] args) {
        // 静态内部类可以在外部类的静态方法中被实例化；
        Test test = new Test();
        test.getName();

        // 非静态的内部类就需要通过外部类来实例化
        Innerclass innerclass = new Innerclass();
        Test1 test1 = innerclass.new Test1();
        System.out.println(test1.age);
    }
}
