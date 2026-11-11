

public class Director extends Employee {

    public Director(String name, Zoo zoo) {
        super(name, zoo);
    }

    public void buyAnimal(Animal animal) {
        System.out.println("Директор хочет купить животное для зоопарка");
        if (!zoo.hasAnimal(animal)) {
            System.out.println("Купил " + animal.getName());
        }
        if (zoo.hasMoney(animal)) {
            System.out.println("Остаток денег - " + zoo.getMoney());
            zoo.enterAnimal(animal);
        }
        System.out.println("Список всех животных: " + zoo.getAnimals());
    }

    public void sellAnimal(Animal animal) {
        System.out.println("Директор хочет продать животное");
        if (!zoo.hasAnimal(animal) ){
            System.out.println("Животного не существует");
            return;
        }
        if (zoo.addMoneyForAnimal(animal)) {
            System.out.println("Остаток денег - " + zoo.getMoney());
        }
        zoo.removeAnimal(animal);
        System.out.println("Список оставшихся животных " + zoo.getAnimals());
    }

}

