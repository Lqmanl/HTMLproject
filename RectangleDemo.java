class Rectangle {
    private double length;
    private double width;

    public void setLength(double panjang) {
        length = panjang;
    }

    public void setWidth(double lebar) {
        width = lebar;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double getArea() {
        return length * width;
    }
}

import java.util.Scanner;

class RectangleDemo {
    public static void main(String[] args) {
        double kotakLength, kotakWidth;

        Scanner keyboard = new Scanner(System.in);
        Rectangle kotak = new Rectangle();

        System.out.print("What is the box's length?: ");
        kotakLength = keyboard.nextDouble();

        System.out.print("What is the box's width?: ");
        kotakWidth = keyboard.nextDouble();

        kotak.setLength(kotakLength);
        kotak.setWidth(kotakWidth);

        System.out.println("The box's length: " + kotak.getLength());
        System.out.println("The box's width: " + kotak.getWidth());
        System.out.println("The box's area: " + kotak.getArea());
    }
}

