package iuh.fit.se;

/**
 * @description: Rectangle.java - TODO
 * @author: think
 * @version: 1.0
 * @created: Aug 29, 2025 9:50:03 PM
 */
public class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Chiều dài và chiều rộng phải lớn hơn 0");
        }
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Chiều dài phải lớn hơn 0");
        }
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Chiều rộng phải lớn hơn 0");
        }
        this.width = width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public double getArea() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Hình chữ nhật [chiều dài = " + length + ", chiều rộng = " + width + "]";
    }
}

