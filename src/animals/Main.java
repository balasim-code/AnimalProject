package animals;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[3];
        animals[0] = new Dog("Rex", 3, 20.5, "black", "Labrador");
        animals[1] = new Pigeon("Sky", 1, 0.4, "grey", "City");
        animals[2] = new Blowfish("Puffy", 2, 1.0, "saltwater", true);

        AnimalBehavior[] behaviors = new AnimalBehavior[3];
        behaviors[0] = (Dog) animals[0];
        behaviors[1] = (Pigeon) animals[1];
        behaviors[2] = (Blowfish) animals[2];

        for (AnimalBehavior b : behaviors) {
            b.sleep();
        }

        for (Animal a : animals) {
            a.move();
        }

        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }
    }
}
