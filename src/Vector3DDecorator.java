public class Vector3DDecorator implements IVector {

    private IVector srcVector;
    private double z;

    public Vector3DDecorator(IVector srcVector, double z) {
        this.srcVector = srcVector;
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
        double[] v = srcVector.getComponents();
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
        return srcVector;
    }
}
