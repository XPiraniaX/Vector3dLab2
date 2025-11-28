public class Vector2D implements IVector {

    private double x;
    private double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double abs() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public double cdot(IVector param) {
        double[] v = param.getComponents();
        return x * v[0] + y * v[1];
    }

    @Override
    public double[] getComponents() {
        return new double[]{x, y, 0};
    }
}
