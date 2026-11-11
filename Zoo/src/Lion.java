public class Lion extends Animal{
    public Lion(String name, int hunger, int health, int price) {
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
        System.out.println("Лев - " + getName() + " Ррррррр!");
    }

    @Override
    public int getPrice() {
        return super.getPrice();
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public String toString() {
        return "Lion{" +
                "name='" + getName() + '\'' +
                '}';
    }
}
