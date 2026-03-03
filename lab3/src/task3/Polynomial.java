package task3;

import java.util.ArrayList;
import java.util.List;

class Polynomial<T extends PolynomialFactor<T>> {
    private final List<T> factors;

    Polynomial(List<T> factors) {
        this.factors = factors;
    }
    Polynomial() {
        factors = new ArrayList<>();
    }

    public List<T> getFactors() {
        return factors;
    }

    public Polynomial<T> sum(Polynomial<T> other) {
        List<T> f1; // коэффициенты полинома большей степени
        List<T> f2; // коэффициенты полинома меньшей степени
        if (this.getFactors().size() > other.getFactors().size()) {
            f1 = new ArrayList<>(this.getFactors()); // Чтобы не изменить к-ты исходного полинома создаём копию
            f2 = other.getFactors();
        } else {
            f1 = new ArrayList<>(other.getFactors()); // Чтобы не изменить к-ты исходного полинома создаём копию
            f2 = this.getFactors();
        }

        for (int i = 0; i < f2.size(); i++)
            f1.set(i, f1.get(i).sum(f2.get(i))); // Суммируем степени, которые есть в обоих полиномах
        return new Polynomial<>(f1);
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("(" + factors.getLast() + ")x^" + (factors.size() - 1));
        for (int i = factors.size()-2; i >= 0; i--)
            s.append(" + (").append(factors.get(i)).append(")x^").append(i);
        return s.toString();
    }
}
