package vectorshandler;

public final class Vector2 extends AbstractVector<Vector2> {
    public Vector2(double x, double y) {
        super(x, y);
    }

    public double x() { return get(0); }
    public double y() { return get(1); }

    @Override
    protected Vector2 create(double[] v) {
        return new Vector2(v[0], v[1]);
    }
}


