package lab09;

abstract class Pet {
    private String nume;
    private int varsta;
    abstract void sunet();

    public Pet(String nume, int varsta) {
        this.nume = nume;
        this.varsta = varsta;
    }
}
