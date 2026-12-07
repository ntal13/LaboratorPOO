package lab09;

public class Cat extends Pet{

    public Cat(String nume, int varsta) {
        super(nume, varsta);
    }

    @Override
    void sunet() {
        System.out.println("miau");
    }
}
