public class Exercise2 {
    public static void main(String[] args) {
        //Exercise2 e2 = new Exercise2("hhh", "");
        
    }
}

class Employee {
    private String name;
    private String gender;
    private int age;
    private String job;
    private double salary;

    public Employee(String name, String gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
    }

    public Employee(String job, double salary) {
        this.job = job;
        this.salary = salary;
    }

    public Employee(String name, String gender, int age, String job, double salary) {
        // Employee(name, gender, age);
        // Employee(job, salary);
        this(name, gender, age);
        this.job = job;
        this.salary = salary;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return this.gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getJob() {
        return this.job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public Double getSalary() {
        return this.salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
