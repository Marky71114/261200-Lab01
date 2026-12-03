import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Turtle kai = new Turtle();
        kai.up();
        kai.speed(2);
        int step = 100;

        kai.backward(20);
        kai.right(90);
        kai.forward(50);
        kai.left(90);

        kai.down();
        kai.penColor(new Color(139, 69, 19));
        for (int i = 0; i < 2; i++){
            kai.forward(40);
            kai.left(90);
            kai.forward(50);
            kai.left(90);
        }
        kai.up();

        kai.left(90);
        kai.forward(50);
        kai.right(90);
        kai.backward(60);

        for (int i = 0; i < 3; i++){
            int side = step + 60 - (i * 40);

            kai.down();
            kai.penColor(Color.green);
            for (int j = 0; j < 3; j++){
                kai.forward(side);
                kai.left(120);
            }
            kai.up();

            kai.forward(side / 2 - 8);
            kai.down();
            if (i % 2 == 0) {
                kai.penColor(Color.red);
            } else {
                kai.penColor(Color.blue);
            }
            for (int j = 0; j < 4; j++){
                kai.forward(16);
                kai.left(90);
            }
            kai.up();
            kai.backward(side / 2 - 8);

            kai.left(90);
            kai.forward(70);
            kai.right(90);
            kai.forward(20);
        }

        kai.forward(20);
        kai.left(90);
        kai.down();
        kai.penColor(Color.yellow);
        for (int i = 0; i < 5; i++){
            kai.forward(30);
            kai.right(144);
        }
        kai.up();
    }
}