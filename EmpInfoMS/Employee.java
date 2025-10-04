/*
 * 功能需求：
添加员工信息：用户输入员工的姓名、工号、年龄、部门，将其存储在系统中。
删除员工信息：根据员工的学号或姓名，删除对应的员工记录。
查询员工信息：根据工号或姓名，查找并显示特定的员工信息。
显示所有员工信息：列出系统中所有员工的信息。
保存和加载数据：将员工信息保存到文件中，程序启动时加载文件中的数据。
*/

public class Employee {
    private String name;
    private String emp_id;
    private int emp_age;
    private String department;

    public Employee(String name, String emp_id, int emp_age, String department) {
        this.name = name;
        this.emp_id = emp_id;
        this.emp_age = emp_age;
        this.department = department;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmpid() {
        return this.emp_id;
    }

    public void setEmpid(String emp_id) {
        this.emp_id = emp_id;
    }
    public int getEmpAge() {
        return this.emp_age;
    }

    public void setEmpAge(int emp_age) {
        this.emp_age = emp_age;
    }
    public String getDepartment() {
        return this.department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}