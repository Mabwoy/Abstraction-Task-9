public class Dog extends Animal {
    private String breed;
    private String sex;

    public Dog(String name, int age, String breed, String type, String sex) {
        super(name, age,type);
        this.breed = breed;
        this.sex = sex;
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof Woof!");
    }

    public void fetch() {
        System.out.println(name + " is fetching the ball");
    }
}