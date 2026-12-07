package lab09;

public class Dog extends Pet{

    public Dog(String nume, int varsta) {
        super(nume, varsta);
    }

    @Override
    void sunet() {
        System.out.println("wau");
    }
}
