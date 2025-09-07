public class Student {

    // 实现私有
    private String name;
    private int id;
    private char sex;
    private  int age;


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age>120 || age <0){
            this.age = 0;
        }
        else {
            this.age = age;
        }

    }

    public char getSex() {
        return sex;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }
}
