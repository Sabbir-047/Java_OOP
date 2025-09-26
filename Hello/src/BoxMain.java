class Box {
    double height, width;

    Box(double h, double w) {
        height = h;
        width = w;
    }

    void display() {
        System.out.println("Height: " + height);
        System.out.println("Width: " + width);
    }
}

public class BoxMain {
    public static void main(String[] args) {
        Box myBox = new Box(10, 5);
        myBox.display();
    }
}

