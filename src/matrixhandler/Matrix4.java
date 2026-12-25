package matrixhandler;

import vectorshandler.Vector4;

public final class Matrix4 extends AbstractMatrix<Matrix4, Vector4> {
    public static final Matrix4 ZERO = new Matrix4(new double[4][4]);

    public static final Matrix4 IDENTITY = new Matrix4(new double[][] {
            {1, 0, 0, 0},
            {0, 1, 0, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 1}
    });

    public Matrix4(double[][] source) {
        super(4, source);
    }

    public Matrix4(double a11, double a12, double a13, double a14,
                   double a21, double a22, double a23, double a24,
                   double a31, double a32, double a33, double a34,
                   double a41, double a42, double a43, double a44) {
        this(new double[][] {
                {a11, a12, a13, a14},
                {a21, a22, a23, a24},
                {a31, a32, a33, a34},
                {a41, a42, a43, a44}
        });
    }

    @Override
    protected Matrix4 create(double[][] data) {
        return new Matrix4(data);
    }

    @Override
    protected Vector4 createVector(double[] d) {
        return new Vector4(d[0], d[1], d[2], d[3]);
    }

    public Matrix3 minor(int row, int col) {
        double[][] data = new double[3][3];

        for (int i = 0, ri = 0; i < 4; i++) {
            if (i == row) continue;
            for (int j = 0, rj = 0; j < 4; j++) {
                if (j == col) continue;
                data[ri][rj] = get(i, j);
                rj++;
            }
            ri++;
        }

        return new Matrix3(data);
    }

    // Переопределение: для 4x4 используется разложение по первой строке
    @Override
    public double determinant() {
        double det = 0;

        for (int j = 0; j < 4; j++) {
            double sign = (j % 2 == 0) ? 1 : -1;

            det += sign * get(0, j) * minor(0, j).determinant();
        }

        return det;
    }
}
