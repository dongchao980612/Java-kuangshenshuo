//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        Student xiaoming = new Student();
        xiaoming.name="小明";
        xiaoming.age=35;
        System.out.println(xiaoming.name);
        System.out.println(xiaoming.age);
        xiaoming.study();

        Student xiaohong = new Student();
        xiaohong.name="小红";
        xiaohong.age=30;
        System.out.println(xiaohong.name);
        System.out.println(xiaohong.age);
        xiaohong.study();

    }
}