public class Cat extends Animal {
    int age;

    @Override
    public String toString() {
        return "Cat{" + "age=" + age + '}';
    }

    public Cat() {
        System.out.println("Конструктор Кота вызван");
        amountOfAnimals++;

    }
}
