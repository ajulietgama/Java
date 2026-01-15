import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner ingreso = new Scanner(System.in);
        System.out.println("Enter username");
        String name = ingreso.nextLine();

        pigAbstract myPig = new pigAbstract(); // Create a Pig object
        myPig.animalSound();
        myPig.sleep();

        Goat mygoat = new Goat();
        mygoat.jump();
        mygoat.animalsSound();


        int[] test1 = {1, 3, 6, 4, 1, 2};
        int[] test2 = {1, 2, 3};
        int[] test3 = {-1, -3};

        Cars car1 = new Cars("Corvette",5);

        System.out.println(car1.brand);
        System.out.println(car1.model);

        Cat panchita = new Cat("Pancha",12,"Reserva de madelena");
        System.out.println(panchita.name);

        int z = 5;
        ++z; // Increment x by 1
        --z;//decrement by 1
        System.out.println(z);

        String txt = "   Hello World   ";
        System.out.println("Before: [" + txt + "]");
        System.out.println(txt.trim());

        System.out.println(Solution.smallestMissingPositive(test1)); // 5
        System.out.println(Solution.smallestMissingPositive(test2)); // 4
        System.out.println(Solution.smallestMissingPositive(test3)); // 1

        int[] transactions = {300,1000,200,300,2000};
        Object[] result = TransactionAnalyzer.analyzeTransactions(transactions);

        String[] cars = {"volvo","mazda"};
        String value = "volvo";

        for(String car : cars) {
            if (value == car){
                System.out.println("fue encontrado "+value);
            }

        }

        int[] numbers = {1,4,6,78,2};

        int greatest = numbers[0];


        for(int num:numbers){
            if(num>greatest){
                greatest = num;
            }

        }

        System.out.println("el valor mayor "+ greatest);

        Person juliet = new Person();
        juliet.setName("Juliet");
        juliet.setAge(30);
        juliet.setCountry("Colombia");

        System.out.println(juliet.getName());

        int lowest = numbers[0];

        for(int  num:numbers){
            if(num<lowest){
                lowest = num;
            }
        }


        System.out.println("el menor valor "+ lowest);

        Animal myAnimal = new Animal();
        Animal myLion = new Lion();
        Animal myDog = new Dog();

        myAnimal.animalSound();
        myLion.animalSound();


        System.out.println(result[0]);
        System.out.println(result[1]);
        System.out.println(result[2]);
        System.out.println(result[3]);
    }
}
