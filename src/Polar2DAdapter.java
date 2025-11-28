public class Polar2DAdapter {

    private Vector2D srcVector;

    public Polar2DAdapter(Vector2D srcVector) {
        this.srcVector = srcVector;
    }

    public double abs() {
        return this.srcVector.abs();
    }

    public double cdot(IVector param) {
        return this.srcVector.cdot(param);
    }

    public double[] getComponents() {
        return this.srcVector.getComponents();
    }

    public double getAngle() {
        double[] v = srcVector.getComponents();
        return Math.atan2(v[1], v[0]);
    }
}
