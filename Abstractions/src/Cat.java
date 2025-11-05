public class Cat extends Animal {
    private String color;
    private int heigh;

    public Cat(String name, int age, String color, int heigh) {
        super(name, age, color);
        this.color = color;
        this.heigh = heigh;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow Meow!");
    }

    public void climb() {
        System.out.println(name + " is climbing the tree");
    }
}