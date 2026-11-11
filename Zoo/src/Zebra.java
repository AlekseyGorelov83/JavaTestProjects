public class Zebra extends Animal{

    public Zebra(String name, int hunger, int health, int price) {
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
        System.out.println("Зебра - " + getName() + " Ку-ва-ха!");
    }
     @Override
    public int getPrice() {
        return super.getPrice();
    }

    @Override
    public void play(Animal animal) {
        super.play(animal);
    }

    @Override
    public String getName() {
        return super.getName();
    }
    @Override
    public String toString() {
        return "Zebra{" +
                "name='" + getName() + '\'' +
                '}';
    }
}
