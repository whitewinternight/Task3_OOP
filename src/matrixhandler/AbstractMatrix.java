package matrixhandler;

import vectorshandler.AbstractVector;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.DoubleBinaryOperator;

public abstract class AbstractMatrix<M extends AbstractMatrix<M, V>, V extends AbstractVector<V>>
        implements MatrixMath<M, V> {
    private final double[][] m;

    protected AbstractMatrix(int size, double[][] source) {
        Objects.requireNonNull(source, "Matrix data cannot be null");
        String error = "Matrix must be " + size + "x" + size;
        if (source.length != size) throw new IllegalArgumentException(error);

        m = new double[size][size];
        for (int i = 0; i < size; i++) {
            Objects.requireNonNull(source[i], "Matrix row cannot be null");
            if (source[i].length != size) throw new IllegalArgumentException(error);
            for (int j = 0; j < size; j++) {
                m[i][j] = source[i][j] + 0.0; // превращает -0.0 в 0.0
            }
        }
    }


    protected abstract M create(double[][] data);

    protected abstract V createVector(double[] data);

    public int size() {
        return m.length;
    }

    public double[] get(int i) {
        return m[i].clone();
    }

    public double get(int i, int j) {
        return m[i][j];
    }

    private M combine(M other, DoubleBinaryOperator operator) {
        Objects.requireNonNull(other, "Matrix cannot be null");
        double[][] data = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                data[i][j] = operator.applyAsDouble(get(i, j), other.get(i, j));
            }
        }
        return create(data);
    }

    @Override
    public M add(M other) {
        return combine(other, Double::sum);
    }

    @Override
    public M subtract(M other) {
        return combine(other, (a, b) -> a - b);
    }

    // Перегрузка: три метода multiply с разными параметрами (полиморфизм при компиляции)
    @Override
    public M multiply(double lambda) {
        double[][] data = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                data[i][j] = get(i, j) * lambda;
            }
        }
        return create(data);
    }

    @Override
    public M multiply(M other) {
        Objects.requireNonNull(other, "Matrix cannot be null");
        double[][] data = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                for (int k = 0; k < size(); k++) {
                    data[i][j] += get(i, k) * other.get(k, j);
                }
            }
        }
        return create(data);
    }

    @Override
    public V multiply(V v) {
        Objects.requireNonNull(v, "Vector cannot be null");
        double[] result = new double[size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                result[i] += get(i, j) * v.get(j);
            }
        }
        return createVector(result);
    }

    @Override
    public M transpose() {
        double[][] data = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                data[i][j] = get(j, i);
            }
        }
        return create(data);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return Arrays.deepEquals(m, ((AbstractMatrix<?, ?>) o).m);
    }

    @Override
    public int hashCode() {
        return Arrays.deepHashCode(m);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (double[] row : m) {
            sb.append(Arrays.toString(row)).append('\n');
        }
        return sb.toString();
    }
}
