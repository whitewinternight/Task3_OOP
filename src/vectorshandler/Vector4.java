package vectorshandler;

public final class Vector4 extends AbstractVector<Vector4> {
    public Vector4(double x, double y, double z, double w) {
        super(x, y, z, w);
    }

    public double x() { return get(0); }
    public double y() { return get(1); }
    public double z() { return get(2); }
    public double w() { return get(3); }

    @Override
    protected Vector4 create(double[] v) {
        return new Vector4(v[0], v[1], v[2], v[3]);
    }
}
