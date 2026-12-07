package lab08;

public class Main {
    static void main(String[] args) {
        Numeric c1 = new Complex(2,3);
        Numeric c2 = new Complex(-4, -7);
        System.out.println(c1.toString());
        System.out.println(c2.toString());
        System.out.println(c1.addition(c2).toString());
        System.out.println(c1.subtraction(c2).toString());
        System.out.println(c1.multiplication(c2).toString());

        Numeric f1 = new Fraction(3, 5);
        Numeric f2 = new Fraction(2, 3);
        System.out.println(f1.toString());
        System.out.println(f2.toString());
        System.out.println(f1.addition(f2).toString());
        System.out.println(f1.subtraction(f2).toString());
        System.out.println(f1.multiplication(f2).toString());
    }
}
