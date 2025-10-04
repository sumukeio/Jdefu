public class Exercise3 {
    public static void main(String[] args) {
        Circle circle = new Circle();
        PassObject passObject = new PassObject();
        passObject.printAreas(circle, 5);
    }
}

class Circle {
    private double radius;
    public double findArea(double radius) {
        double area = radius * radius * Math.PI;
        return area;
    }
    public void setRadius(double radius) { // 漏了这个
        this.radius = radius;
    }
}

class PassObject {
    public void printAreas(Circle c, int times) {
        // 打印输出1-times之间每个整数半径值，及对应面积
        for(int i = 1; i <= times; i++) {
            c.setRadius(i);
            System.out.println("圆的半径为" + (double)i + "时，圆的面积=" + c.findArea(i));
        }
    }
}