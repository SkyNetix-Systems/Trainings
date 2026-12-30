class Animal {
    String name;

    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat says meow!");
    }
}

public class PetShelter {
    static void main() {
        Animal animal = new Cat();
        animal.sound();
    }
}
