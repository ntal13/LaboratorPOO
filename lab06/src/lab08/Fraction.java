package lab08;

public class Fraction implements Numeric{
    private int numerator, denominator;

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    @Override
    public String toString() {
        if(numerator == 0){
            return "0";
        }
        else if(denominator == 0){
            return "Invalid";
        }
        else if(numerator < 0 && denominator < 0){
            return -1 * numerator + "/" + -1 * denominator;
        }
        else{
            return numerator + "/" + denominator;
        }
    }

    @Override
    public Numeric addition(Numeric a) {
        Fraction f = (Fraction) a;
        return new Fraction(f.numerator + this.numerator, f.denominator * this.denominator);
    }

    @Override
    public Numeric subtraction(Numeric a) {
        Fraction f = (Fraction) a;
        return new Fraction(f.numerator - this.numerator, f.denominator * this.denominator);
    }

    @Override
    public Numeric multiplication(Numeric a) {
        Fraction f = (Fraction) a;
        return new Fraction(f.numerator * this.numerator, f.denominator * this.denominator);
    }
}
