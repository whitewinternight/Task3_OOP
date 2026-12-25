package vectorshandler;

public final class Vector3 extends AbstractVector<Vector3> {
    public Vector3(double x, double y, double z) {
        super(x, y, z);
    }

    public double x() { return get(0); }
    public double y() { return get(1); }
    public double z() { return get(2); }

    @Override
    protected Vector3 create(double[] v) {
        return new Vector3(v[0], v[1], v[2]);
    }

    // Собственное поведение: векторное произведение есть только в 3D
    public Vector3 vectorProduct(Vector3 v) {
        double i = y() * v.z() - z() * v.y();
        double j = z() * v.x() - x() * v.z();
        double k = x() * v.y() - y() * v.x();

        return new Vector3(i, j, k);
    }
}
