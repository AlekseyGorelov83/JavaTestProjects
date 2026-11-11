public class Elephant extends Animal {


    public Elephant(String name, int hunger, int health, int price) {
        super(name, hunger, health, price);
    }

    @Override
    public boolean isHungry() {
       return super.isHungry();
    }

    @Override
    public boolean isHealthy() {
       return super.isHealthy();
    }

    @Override
    public void makeSound() {
        super.makeSound();
        System.out.println("Слон - " + getName() + " Хру-у-у!");
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public int getPrice() {
        return super.getPrice();
    }

    @Override
    public String toString() {
        return "Elephant{" +
                "name='" + getName() + '\'' +
                '}';
    }
}
