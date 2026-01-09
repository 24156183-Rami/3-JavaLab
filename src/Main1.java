import java.util.Scanner;

class Sheet {
    int length, width;

    int cost2D() {
        return length * width * 40;
    }
}

class Box extends Sheet {
    int height;

    int cost3D() {
        return length * width * height * 60;
    }
}

public class Main1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Box b = new Box();

        System.out.print("Enter length: ");
        b.length = sc.nextInt();

        System.out.print("Enter width: ");
        b.width = sc.nextInt();

        System.out.print("Enter height: ");
        b.height = sc.nextInt();

        System.out.println("Cost of 2D Sheet = Rs " + b.cost2D());
        System.out.println("Cost of 3D Box = Rs " + b.cost3D());
    }
}
