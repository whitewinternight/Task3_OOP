package matrixhandler;

import vectorshandler.Vector3;

public final class Matrix3 extends AbstractMatrix<Matrix3, Vector3> {
    public static final Matrix3 ZERO = new Matrix3(new double[3][3]);

    public static final Matrix3 IDENTITY = new Matrix3(new double[][] {
            {1, 0, 0},
            {0, 1, 0},
            {0, 0, 1}
    });

    public Matrix3(double[][] source) {
        super(3, source);
    }

    public Matrix3(double a11, double a12, double a13,
                   double a21, double a22, double a23,
                   double a31, double a32, double a33) {
        this(new double[][] {
                {a11, a12, a13},
                {a21, a22, a23},
                {a31, a32, a33}
        });
    }

    @Override
    protected Matrix3 create(double[][] data) {
        return new Matrix3(data);
    }

    @Override
    protected Vector3 createVector(double[] d) {
        return new Vector3(d[0], d[1], d[2]);
    }

    // Переопределение: для 3x3 используется правило Саррюса
    @Override
    public double determinant() {
        return get(0, 0) * get(1, 1) * get(2, 2) +
                get(0, 1) * get(1, 2) * get(2, 0) +
                get(0, 2) * get(1, 0) * get(2, 1) -
                get(0, 2) * get(1, 1) * get(2, 0) -
                get(0, 0) * get(1, 2) * get(2, 1) -
                get(0, 1) * get(1, 0) * get(2, 2);
    }
}
