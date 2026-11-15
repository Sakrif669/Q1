public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog("Gertrude, 18 years old");
        Cat cat = new Cat("Catman, 9 years old");

        Vet vet = new Vet("Dr Svetlana");

        vet.vaccinate(dog);

        vet.vaccinate(cat);
    }
}