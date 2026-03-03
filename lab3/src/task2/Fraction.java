package task2;

import task3.PolynomialFactor;

public class Fraction implements PolynomialFactor<Fraction> {
    private int m; // Числитель
    private int n; // Знаменатель

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        if (denominator < 0)
        {
            this.m = -numerator;
            this.n = -denominator;
        } else {
            this.m = numerator;
            this.n = denominator;
        }
        while (reduceFraction());
    }

    private boolean reduceFraction(){
        var min = Math.max(Math.sqrt(Math.min(Math.abs(this.m), Math.abs(this.n))), 4);
        for (int i = 2; i <= min; i++) {
            if (Math.abs(this.m) % i == 0 && Math.abs(this.n) % i == 0){
                this.m /= i;
                this.n /= i;
                return true;
            }
        }
        return false;
    }

    public int getM() { return m; }
    public int getN() { return n; }


    public Fraction sum(Fraction other) {
        if (this.n == other.n)
            return new Fraction(this.m + other.m, this.n);
        else
            return new Fraction(this.m * other.n + other.m * this.n, this.n * other.n);
    }

    public Fraction sub(Fraction other) {
        if (this.n == other.n)
            return new Fraction(this.m - other.m, this.n);
        else
            return new Fraction(this.m * other.n - other.m * this.n, this.n * other.n);
    }

    public Fraction mul(Fraction other) {
        return new Fraction(this.m * other.m, this.n * other.n);
    }

    public Fraction div(Fraction other) {
        return new Fraction(this.m * other.n, this.n * other.m);
    }

    @Override
    public String toString() {
        return m + "/" + n;
    }
}
