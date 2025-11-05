public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("UG Buddy", 3, "Golden Retriever", "Big France King", "Male");
        Cat cat = new Cat("Whiskers", 2, "Black", 5);
        Bird bird = new Bird("Tweety", 1, true, "Pinky Canan");
        Bird penguin = new Bird("Pingu", 4, false, "Penuina King");

        Animal[] animals = {dog, cat, bird, penguin};

        System.out.println("=== ANIMAL WORLD ===");
        for (Animal animal : animals) {
            animal.eat();
            animal.makeSound();

            System.out.println("---");
        }
    }
}


