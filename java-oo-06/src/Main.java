
public class Main {
    public static void main(String[] args) {
        Pet dog = new Pet();
        Pet cat = new Pet();
        dog.age=3;
        dog.name="wang cai";

        dog.shout();
        System.out.println(dog.name);
        System.out.println(dog.age);

    }
}