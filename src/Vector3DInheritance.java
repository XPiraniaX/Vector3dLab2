public class Vector3DInheritance extends Vector2D {

    private double z;

    public Vector3DInheritance(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    @Override
    public double abs() {
        double[] v = getComponents();
        return Math.sqrt(v[0]*v[0] + v[1]*v[1] + v[2]*v[2]);
    }

    @Override
    public double cdot(IVector param) {
        double[] a = getComponents();
        double[] b = param.getComponents();
        return a[0]*b[0] + a[1]*b[1] + a[2]*b[2];
    }

    @Override
    public double[] getComponents() {
        double[] v = super.getComponents();
        return new double[]{v[0], v[1], z};
    }

    public Vector3DInheritance cross(IVector param) {
        double[] a = getComponents();
        double[] b = param.getComponents();

        double cx = a[1]*b[2] - a[2]*b[1];
        double cy = a[2]*b[0] - a[0]*b[2];
        double cz = a[0]*b[1] - a[1]*b[0];

        return new Vector3DInheritance(cx, cy, cz);
    }

    public IVector getSrcV() {
        return this;
    }
}
