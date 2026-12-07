package lab09;

public class Main {
    static void main(String[] args) {
        Dog dog = new Dog("Dexter", 5);
        PetHotel petHotel = new PetHotel();
        petHotel.checkIn(dog);
        System.out.println(petHotel.nrPets());
        petHotel.checkOut(dog);
        System.out.println(petHotel.nrPets());
        dog.sunet();
        Cat cat = new Cat("macsa", 8);
        cat.sunet();
    }
}
