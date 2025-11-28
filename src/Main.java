public class Main {

    static void printCartesian(IVector v) {
        double[] c = v.getComponents();
        System.out.printf("[%.2f, %.2f, %.2f]\n", c[0], c[1], c[2]);
    }

    static void printPolar(Vector2D v) {
        Polar2DAdapter p = new Polar2DAdapter(v);
        System.out.printf("r = %.2f, φ = %.2f rad\n", p.abs(), p.getAngle());
    }

    public static void main(String[] args) {

        Vector2D v1 = new Vector2D(3, 4);
        Vector2DPolarInheritance v2 = new Vector2DPolarInheritance(-2, 5);
        Vector3DInheritance v3 = new Vector3DInheritance(1, 2, 3);

        IVector[] vectors = {v1, v2, v3};

        System.out.println("---- WSPÓŁRZĘDNE ----\n");

        for (IVector v : vectors) {
            printCartesian(v);

            if (v instanceof Vector2D)
                printPolar((Vector2D) v);

            System.out.println();
        }

        System.out.println("---- ILOCZYN SKALARNY ----\n");

        for (int i = 0; i < vectors.length; i++) {
            for (int j = i + 1; j < vectors.length; j++) {
                System.out.printf("v%d · v%d = %.2f\n",
                        i + 1, j + 1,
                        vectors[i].cdot(vectors[j]));
            }
        }

        System.out.println("\n---- ILOCZYN WEKTOROWY ----\n");

        for (int i = 0; i < vectors.length; i++) {
            for (int j = i + 1; j < vectors.length; j++) {

                Vector3DDecorator a =
                        new Vector3DDecorator(vectors[i], vectors[i].getComponents()[2]);

                Vector3DDecorator b =
                        new Vector3DDecorator(vectors[j], vectors[j].getComponents()[2]);

                Vector3DInheritance cross = a.cross(b);

                System.out.printf("v%d × v%d = ", i + 1, j + 1);
                printCartesian(cross);
            }
        }
    }
}
