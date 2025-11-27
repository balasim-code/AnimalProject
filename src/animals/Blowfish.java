package animals;

public class Blowfish extends Fish implements AnimalBehavior {

    private boolean poisonous;

    public Blowfish() {}

    public Blowfish(String name, int age, double weight, String waterType, boolean poisonous) {
        super(name, age, weight, waterType);
        this.poisonous = poisonous;
    }

    public Blowfish(String name, boolean poisonous) {
        super(name, "saltwater");
        this.poisonous = poisonous;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " eats crustaceans.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " is quiet.");
    }

    @Override
    public void sleep() {
        System.out.println("Blowfish sleeps.");
    }

    @Override
    public void move() {
        System.out.println("Blowfish swim");
    }

    public boolean isPoisonous() {
        return poisonous;
    }

    public void setPoisonous(boolean poisonous) {
        this.poisonous = poisonous;
    }

    @Override
    public String toString() {
        return super.toString() + ", poisonous=" + poisonous + "}";
    }
}

