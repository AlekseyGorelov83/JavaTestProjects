import java.util.ArrayList;
import java.util.List;

public class Zoo {
    private int money;
    private String name;
    private List<Animal> animals = new ArrayList<>();


    public Zoo(int money, String name) {
        this.money = money;
        this.name = name;
    }

    public boolean hasAnimal(Animal animal) {
        if (animals.contains(animal) == false){
            return false;
    }
      return true;
}

public boolean hasMoney(Animal animal) {
    if (money < animal.getPrice()) {
        System.out.println("Денег не хватает на животное");
        return false;
    } else {
        money = money - animal.getPrice();
        return true;
    }
}

public void enterAnimal(Animal animal) {
    animals.add(animal);
}


public boolean hasAnimalInList(Animal animal) {
    if (animals.isEmpty()) {
        System.out.println("Животных нет в списке");
        return false;
    }
    return true;
}

public boolean addMoneyForAnimal(Animal animal) {
    money = money + animal.getPrice();
    return true;
}

public void removeAnimal(Animal animal) {
    animals.remove(animal);
}

public String getName() {
    return name;
}

public List<Animal> getAnimals() {
    return animals;
}

public int getMoney() {
    return money;
}

}
