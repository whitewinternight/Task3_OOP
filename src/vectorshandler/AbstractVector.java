package vectorshandler;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.DoubleBinaryOperator;


public abstract class AbstractVector<T extends AbstractVector<T>> implements VectorMath<T> {
    private final double[] components;

    protected AbstractVector(double... values) {
        components = new double[values.length];
        for (int i = 0; i < values.length; i++) {
            components[i] = values[i] + 0.0; // превращает -0.0 в 0.0
        }
    }


    protected abstract T create(double[] values);

    public int size() {
        return components.length;
    }

    public double get(int i) {
        return components[i];
    }

    private T combine(T v, DoubleBinaryOperator operator) {
        Objects.requireNonNull(v, "Vector cannot be null");
        double[] result = new double[size()];
        for (int i = 0; i < size(); i++) {
            result[i] = operator.applyAsDouble(get(i), v.get(i));
        }
        return create(result);
    }

    @Override
    public T add(T v) {
        return combine(v, Double::sum);
    }

    @Override
    public T subtract(T v) {
        return combine(v, (a, b) -> a - b);
    }

    @Override
    public T multiply(double lambda) {
        double[] result = new double[size()];
        for (int i = 0; i < size(); i++) {
            result[i] = get(i) * lambda;
        }
        return create(result);
    }

    @Override
    public double dotProduct(T v) {
        Objects.requireNonNull(v, "Vector cannot be null");
        double sum = 0;
        for (int i = 0; i < size(); i++) {
            sum += get(i) * v.get(i);
        }
        return sum;
    }

    @Override
    public double length() {
        double sum = 0;
        for (double c : components) {
            sum += c * c;
        }
        return Math.sqrt(sum);
    }

    @Override
    public boolean isCloseTo(T v, double eps) {
        Objects.requireNonNull(v, "Vector cannot be null");
        for (int i = 0; i < size(); i++) {
            if (!(Math.abs(get(i) - v.get(i)) <= eps)) return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return Arrays.equals(components, ((AbstractVector<?>) o).components);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(components);
    }

    @Override
    public String toString() {
        String s = Arrays.toString(components);
        return "(" + s.substring(1, s.length() - 1) + ")";
    }
}
