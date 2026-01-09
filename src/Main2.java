import java.util.Scanner;

// Renamed Plate class
class Plate2 {
    int length, width;

    Plate2(int l, int w) {
        length = l;
        width = w;
        System.out.println("Plate: " + length + ", " + width);
    }
}

// Renamed Box class
class Box2 extends Plate2 {
    int height;

    Box2(int l, int w, int h) {
        super(l, w);
        height = h;
        System.out.println("Box Height: " + height);
    }
}

// Renamed WoodBox class
class WoodBox2 extends Box2 {
    int thick;

    WoodBox2(int l, int w, int h, int t) {
        super(l, w, h);
        thick = t;
        System.out.println("WoodBox Thickness: " + thick);
    }
}

public class Main2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int l = sc.nextInt();

        System.out.print("Enter width: ");
        int w = sc.nextInt();

        System.out.print("Enter height: ");
        int h = sc.nextInt();

        System.out.print("Enter thickness: ");
        int t = sc.nextInt();

        new WoodBox2(l, w, h, t);
    }
}
