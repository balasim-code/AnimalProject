package animals;

public class Pigeon extends Bird implements AnimalBehavior {

    private String species;

    public Pigeon() {}

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name, "grey");
        this.species = species;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " eats grains.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " coos.");
    }

    @Override
    public void sleep() {
        System.out.println("Pigeon sleeps.");
    }

    @Override
    public void move() {
        System.out.println("Pigeon fly");
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    @Override
    public String toString() {
        return super.toString() + ", species='" + species + "'}";
    }
}
