## 项目设计：学生信息管理系统

### 项目目标：
设计一个简单的学生信息管理系统，允许用户添加、删除、查询和显示学生信息。通过实现这个系统，练习Java的基本语法、面向对象的概念以及文件操作。

### 功能需求：
1. **添加学生信息**：用户输入学生的姓名、学号、年龄、班级，将其存储在系统中。
2. **删除学生信息**：根据学生的学号或姓名，删除对应的学生记录。
3. **查询学生信息**：根据学号或姓名，查找并显示特定的学生信息。
4. **显示所有学生信息**：列出系统中所有学生的信息。
5. **保存和加载数据**：将学生信息保存到文件中，程序启动时加载文件中的数据。

### 类的设计：
1. **Student类**：
   - **属性**：
     - `private String name;` - 学生姓名
     - `private String id;` - 学号（唯一标识）
     - `private int age;` - 年龄
     - `private String grade;` - 班级
   - **方法**：
     - 构造方法：`public Student(String name, String id, int age, String grade)`
     - getter和setter方法，用于访问和修改属性。

2. **StudentManager类**：
   - **属性**：
     - `private List<Student> students;` - 存储学生对象的列表
     - `private String dataFile;` - 数据文件路径
   - **方法**：
     - `public void addStudent(Student student)` - 添加学生
     - `public void removeStudent(String id)` - 根据学号删除学生
     - `public Student queryStudent(String id)` - 根据学号查询学生
     - `public void displayAllStudents()` - 显示所有学生
     - `public void saveData()` - 保存数据到文件
     - `public void loadData()` - 从文件加载数据

3. **Main类**：
   - **方法**：
     - `public static void main(String[] args)` - 程序入口
     - 提供一个简单的文本菜单，供用户选择操作。

### 实现步骤：
1. **创建Student类**：
   - 编写Student类的属性和方法，确保每个属性都有对应的getter和setter方法。

2. **实现StudentManager类**：
   - 初始化学生列表，可以使用ArrayList。
   - 实现添加、删除、查询和显示所有学生的方法。
   - 在添加学生之前，检查学号是否已经存在，避免重复添加。
   - 在删除和查询时，确保所提供的学号或姓名是有效的。
   - 保存数据到文件，可以使用ObjectOutputStream，加载时使用ObjectInputStream。

3. **开发Main类的用户界面**：
   - 使用Scanner读取用户输入。
   - 根据用户的选择，调用相应的StudentManager方法。
   - 提供一个循环菜单，直到用户选择退出程序。

4. **数据持久化**：
   - 在程序结束时，保存当前的学生列表到文件。
   - 程序启动时，检查是否有已保存的数据文件，并加载到学生列表中。

5. **测试和调试**：
   - 编写测试用例，确保每个功能都能正常工作。
   - 处理可能的异常情况，如文件读写异常，输入格式错误等。

### 关键代码示例：

**Student类：**
```java
public class Student {
    private String name;
    private String id;
    private int age;
    private String grade;

    public Student(String name, String id, int age, String grade) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", id=" + id + ", age=" + age + ", grade=" + grade + "]";
    }
}
```

**StudentManager类：**
```java
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students;
    private String dataFile;

    public StudentManager(String dataFile) {
        this.dataFile = dataFile;
        this.students = new ArrayList<>();
        loadData();
    }

    public void addStudent(Student student) {
        // 检查学号是否已经存在
        if (students.stream().anyMatch(s -> s.getId().equals(student.getId()))) {
            System.out.println("学号已存在，无法添加！");
            return;
        }
        students.add(student);
        System.out.println("学生添加成功！");
    }

    public void removeStudent(String id) {
        students.removeIf(student -> student.getId().equals(id));
        System.out.println("学生删除成功！");
    }

    public Student queryStudent(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        System.out.println("未找到该学号的学生！");
        return null;
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("暂无学生信息！");
            return;
        }
        for (Student student : students) {
            System.out.println(student.toString());
        }
    }

    private void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dataFile))) {
            oos.writeObject(students);
            System.out.println("数据已保存！");
        } catch (Exception e) {
            System.out.println("保存数据失败：" + e.getMessage());
        }
    }

    private void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFile))) {
            students = (List<Student>) ois.readObject();
            System.out.println("数据加载成功！");
        } catch (Exception e) {
            System.out.println("加载数据失败：" + e.getMessage());
            students.clear();
        }
    }
}
```

**Main类：**
```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String dataFile = "students.dat";
        StudentManager manager = new StudentManager(dataFile);

        while (true) {
            System.out.println("\n学生信息管理系统");
            System.out.println("1. 添加学生");
            System.out.println("2. 删除学生");
            System.out.println("3. 查询学生");
            System.out.println("4. 显示所有学生");
            System.out.println("5. 退出");
            System.out.print("请输入你的选择：");
            int choice = scanner.nextInt();
            scanner.nextLine(); // 消耗换行符

            switch (choice) {
                case 1:
                    System.out.print("请输入学生姓名：");
                    String name = scanner.nextLine();
                    System.out.print("请输入学号：");
                    String id = scanner.nextLine();
                    System.out.print("请输入年龄：");
                    int age = scanner.nextInt();
                    scanner.nextLine(); // 消耗换行符
                    System.out.print("请输入班级：");
                    String grade = scanner.nextLine();
                    Student student = new Student(name, id, age, grade);
                    manager.addStudent(student);
                    break;
                case 2:
                    System.out.print("请输入学号：");
                    String removeId = scanner.nextLine();
                    manager.removeStudent(removeId);
                    break;
                case 3:
                    System.out.print("请输入学号：");
                    String queryId = scanner.nextLine();
                    Student foundStudent = manager.queryStudent(queryId);
                    if (foundStudent != null) {
                        System.out.println(foundStudent.toString());
                    }
                    break;
                case 4:
                    manager.displayAllStudents();
                    break;
                case 5:
                    manager.saveData();
                    System.out.println("退出系统！");
                    return;
                default:
                    System.out.println("无效的选择，请重新选择！");
            }
        }
    }
}
```

### 项目实现要点：
1. **类的定义**：正确创建Student类，包含必要的属性和方法。
2. **对象的管理**：使用StudentManager来管理学生对象，提供CRUD功能。
3. **数据持久化**：通过文件保存和加载学生数据，防止程序结束后数据丢失。
4. **用户交互**：提供一个简单的命令行界面，方便用户操作。
5. **异常处理**：处理可能的输入错误和文件操作异常，确保程序稳定运行。

通过实现这个项目，我能够全面练习Java的基础知识，包括变量、数据类型、面向对象的基本概念，以及文件操作和异常处理等内容。