package packageAnimal;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AnimalHelper ah = new AnimalHelper();
        Animal cat = new Animal();
        cat.setName("Busan");
        cat.setAge(3);
        cat.setTail(true);
        ah.addAnimal(cat);
        Animal dog = new Animal();
        dog.setName("Bonny");
        dog.setAge(12);
        dog.setTail(true);
        ah.addAnimal(dog);
        Animal parrot = new Animal();
        parrot.setName("Toto");
        parrot.setAge(7);
        parrot.setTail(true);
        ah.addAnimal(parrot);


        for(Animal animal : ah.getAllAnimal()){
            System.out.println(animal);
        }

        System.out.println("----------------------");

        System.out.println("Animal in the database by ID: " + ah.getAnimal(1));

        System.out.println("Removing an animal from the database by ID: " + ah.removeAnimal(3));
    }
}


