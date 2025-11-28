public class Vector2DPolarInheritance extends Vector2D {

    public Vector2DPolarInheritance(double x, double y) {
        super(x, y);
    }

    public double getAngle() {
        double[] v = getComponents();
        return Math.atan2(v[1], v[0]);
    }
}
