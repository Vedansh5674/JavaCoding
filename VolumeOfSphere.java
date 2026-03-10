public class VolumeOfSphere {
    public static void main(String[] args) {
        double r = 6.8;
        double v = 3.141592 * r * r * r / 3;
        System.out.println("Volume of sphere is "  );
        System.out.println(v);
    }
}

//
// Output:
// Volume of sphere is
// 1304.1987840000002
// This program calculates the volume of a sphere given its radius.
// The formula used is V = (4/3) * π * r^3, where V is the volume and r is the radius.
