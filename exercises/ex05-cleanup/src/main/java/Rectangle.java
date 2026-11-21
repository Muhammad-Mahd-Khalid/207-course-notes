/**
 * A rectangle described by its width and height.
 *
 * <p>The rectangle is axis-aligned and is fully described by its two side
 * lengths. Its area is the product of those lengths.
 */
public class Rectangle {

    private double width;
    private double height;

    /**
     * Constructs a rectangle with the given width and height.
     *
     * @param width  the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of this rectangle, i.e. {@code width * height}.
     *
     * @return the area of this rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales this rectangle uniformly by the given factor.
     *
     * <p>Both the width and the height are multiplied by {@code factor}, so the
     * area is multiplied by {@code factor * factor}.
     *
     * @param factor the factor by which to scale this rectangle
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Reports whether this rectangle has a strictly larger area than another.
     *
     * @param other the rectangle to compare against
     * @return {@code true} if this rectangle's area is strictly greater than
     *     {@code other}'s area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}