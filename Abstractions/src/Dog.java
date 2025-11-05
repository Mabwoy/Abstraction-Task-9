public class Dog extends Animal {
    private String breed;
    private String Sex;

    public Dog(String name, int age, String breed, String type, String Sex) {
        super(name, age,type);
        this.breed = breed;
        this.Sex = Sex;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof Woof!");
    }

    public void fetch() {
        System.out.println(name + " is fetching the ball");
    }
}