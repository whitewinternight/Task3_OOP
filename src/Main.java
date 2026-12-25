import matrixhandler.AbstractMatrix;
import matrixhandler.Matrix3;
import matrixhandler.Matrix4;
import vectorshandler.AbstractVector;
import vectorshandler.Vector2;
import vectorshandler.Vector3;
import vectorshandler.Vector4;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Matrix3 m = new Matrix3(7,3,8,12,0,2,4,5,5);

        System.out.println(m);
        System.out.println(m.determinant());

        List<AbstractMatrix<?, ?>> matrices = List.of(m, Matrix4.IDENTITY);
        for (AbstractMatrix<?, ?> matrix : matrices) {
            System.out.println(matrix.getClass().getSimpleName()
                    + ": det = " + matrix.determinant());
        }

        List<AbstractVector<?>> vectors = List.of(
                new Vector2(3, 4),
                new Vector3(1, 2, 2),
                new Vector4(2, 2, 2, 2));
        for (AbstractVector<?> v : vectors) {
            System.out.println(v.getClass().getSimpleName() + " " + v
                    + ": длина = " + v.length()
                    + ", нормированный = " + v.normalize());
        }
    }
}
