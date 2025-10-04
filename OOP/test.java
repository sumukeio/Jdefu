public class test {
    public static void main(String[] args) {
        Dog d1 = new Dog("happt", 0);
        System.out.println(d1.hashCode());
    }
}

class Dog {
        String name;
        int age;
        public Dog(String name, int age) {
            this.name = name;
            this.age = age;
        }
}