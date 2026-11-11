public class Worker extends Employee{
    public Worker(String name, Zoo zoo) {
        super(name, zoo);
    }

    public void feedAnimal(Animal animal){
        if(animal.isHungry()) {
            System.out.println(animal.getName() + " нужен корм");
            System.out.println("Рабочий " + this.name + " дал корм животному");
            System.out.printf(animal.getName() + " ест!");
            animal.setHunger(100);
            System.out.println(animal.getName() + " больше не хочет есть. Уровень его силы равен  " + animal.getHunger());
        }
    }

    public void treatAnimal(Animal animal) {
        if (animal.isHealthy()) {
            System.out.println(animal.getName() + " заболел");
            System.out.println("Рабочий " + this.name + " сделал укол.");
            animal.setHealth(100);
            System.out.println(animal.getName() + " здоров. Уровень его здоровья равен  " + animal.getHealth());
        } else {
            System.out.println(animal.getName() + " здоров");
        }
    }
}

