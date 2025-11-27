package animals;

public class Dog extends Mammal implements AnimalBehavior {

    private String breed;

    public Dog() {}

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    public Dog(String name, String breed) {
        super(name, "brown");
        this.breed = breed;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " eats dog food.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " barks.");
    }

    @Override
    public void sleep() {
        System.out.println("Dog sleeps.");
    }

    @Override
    public void move() {
        System.out.println("Dog run");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public String toString() {
        return super.toString() + ", breed='" + breed + "'}";
    }
}
