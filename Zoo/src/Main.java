import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Animal zebra = new Zebra("Пятнышко", 10, 20, 75);
        Animal zebra1 = new Zebra("Полоска", 20, 20, 75);
        Animal elephant = new Elephant("Бахтион", 40, 70, 130);
        Animal elephant1 = new Elephant("Батон", 60, 50, 135);
        Animal lion = new Lion("Лева", 70, 80, 200);
        Animal lion1 = new Lion("Король", 80, 90, 250);

        Zoo zoo = new Zoo(1000, "Московский зоопарк");
        Director director = new Director("Борис", zoo);
        Worker worker = new Worker("Юрий", zoo);
      director.buyAnimal(zebra);
      director.buyAnimal(zebra);
      director.buyAnimal(zebra1);
      director.sellAnimal(zebra);

//        while (true) {
//            System.out.println("========================================");
//            System.out.println("Выберите действие, введя цифру:");
//            System.out.println("1 - Купить зебру Пятнышко");
//            System.out.println("2 - Купить зебру Полоска");
//            System.out.println("3 - Купить бегемота Бахтион");
//            System.out.println("4 - Купить бегемота Батон");
//            System.out.println("5 - Купить льва Лева");
//            System.out.println("6 - Купить льва Король");
//            System.out.println("7 - Продать зебру Пятнышко");
//            System.out.println("8 - Продать зебру Полоска");
//            System.out.println("9 - Продать бегемота Бахтион");
//            System.out.println("10 - Продать бегемота Батон");
//            System.out.println("11 - Продать льва Лева");
//            System.out.println("12 - Продать льва Король");
//            System.out.println("0 - Выйти из программы");
//            System.out.println("========================================");
//    switch (scanner.nextLine()){
//        case "1" -> director.buyAnimal(zebra);
//        case "2" -> director.buyAnimal(zebra1);
//        case "3" -> director.buyAnimal(elephant);
//        case "4" -> director.buyAnimal(elephant1);
//        case "5" -> director.buyAnimal(lion);
//        case "6" -> director.buyAnimal(lion1);
//
//        case "7" -> director.sellAnimal(zebra);
//        case "8" -> director.sellAnimal(zebra1);
//        case "9" -> director.sellAnimal(elephant);
//        case "10" -> director.sellAnimal(elephant1);
//        case "11" -> director.sellAnimal(lion);
//        case "12" -> director.sellAnimal(lion1);
//        case "0" -> System.exit(0);
//        default -> System.out.println("Невернная команда");
//    }
//        }

    }
}
