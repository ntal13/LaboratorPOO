package lab08;

import java.lang.classfile.CodeModel;

public class Complex implements Numeric{
    private int re, im;

    public Complex(int re, int im) {
        this.re = re;
        this.im = im;
    }

    public int getRe() {
        return re;
    }

    public int getIm() {
        return im;
    }

    public void setRe(int re) {
        this.re = re;
    }

    public void setIm(int im) {
        this.im = im;
    }

    @Override
    public String toString() {
        if (re == 0 && im == 0){
            return "0";
        }
        else if (re != 0 && im == 0){
            return re + "";
        }
        else if (re == 0 && im != 0){
            return im + "i";
        }
        else if (re != 0 && im > 0){
            return re + "+" + im + "i";
        }
        else {
            return re + "" + im + "i";
        }
    }

    @Override
    public Numeric addition(Numeric a) {
        Complex c = (Complex) a;
        return new Complex(c.re + this.re, c.im + this.im);
    }

    @Override
    public Numeric subtraction(Numeric a) {
        Complex c = (Complex) a;
        return new Complex(this.re - c.re, this.im - c.im);
    }

    @Override
    public Numeric multiplication(Numeric a) {
        Complex c = (Complex) a;
        return new Complex(c.re * this.re - c.im * this.im, c.im * this.re + c.re * this.im);
    }
}
