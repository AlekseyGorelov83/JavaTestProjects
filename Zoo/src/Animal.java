public abstract class Animal {
    private String name;
    private int hunger;
    private int health;
    private int price;

    public Animal(String name, int hunger, int health, int price) {
        this.name = name;
        this.hunger = hunger;
        this.health = health;
        this.price = price;
    }

    public Animal() {
    }

    public boolean isHungry() {
        if (hunger <= 20) {
            return true;
        }
        return false;
    }

    public boolean isHealthy() {
        if (health <= 30) {
            return true;
        }
        return false;
    }

    public void makeSound() {
        System.out.println(name + " издает звук");
    }

    public void play(Animal animal) {
        System.out.println(name + " - играет!");
        if (hunger < 40) {
            System.out.println(name + " - не может пока играть нужно покормить!");
            isHungry();
        } else if (health < 0) {
            System.out.println(name + "- не может пока играть нужно полечить");
        } else {
            Math.max(0, hunger -= 40);
            health -= 20;
            System.out.println("Остаток силы - " + hunger);
            System.out.println("Остаток здоровья - " + health);
            if (hunger < 20) {
                isHungry();
            }
            if (health < 30) {
                isHealthy();
            }
        }
    }

    public int getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public int getHunger() {
        return hunger;
    }

    public void setHunger(int hunger) {
        this.hunger = hunger;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getHealth() {
        return health;
    }
}
