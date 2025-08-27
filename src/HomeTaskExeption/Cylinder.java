package HomeTaskExeption;

public class Cylinder {

    private int radius;
    private int height;

    public Cylinder(int radius, int height) {
        if (radius <= 0 || height <= 0) {
            throw new IllegalArgumentException("Cан 0 дон чон болушу керек!");
        }
        this.radius = radius;
        this.height = height;
    }

    public double getArea() {
        return 2 * Math.PI * radius * (height + radius);
    }

    public double getVolume() {
        return Math.PI * radius * radius * height;
    }
}
