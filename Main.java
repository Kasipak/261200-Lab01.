
public class Main {
    public static void main(String[] args) {
        Turtle michelangelo = new Turtle();


        michelangelo.speed(5);
        michelangelo.width(3);


        for (int i = 0; i < 3; i++) {

            int size = 120 - (i * 30);

            michelangelo.up();
            michelangelo.setPosition(-size / 2,
                    -100 + (i * 65), 0);
            michelangelo.penColor("green");
            michelangelo.down();

            for (int j = 0; j < 3; j++) {
                michelangelo.forward(size);
                michelangelo.left(120);
            }
        }

        michelangelo.up();
        michelangelo.setPosition(-15, -120, 0);
        michelangelo.penColor("brown");
        michelangelo.down();

        for (int i = 0; i < 4; i++) {
            michelangelo.forward(30);
            michelangelo.left(90);
        }


        michelangelo.up();
        michelangelo.setPosition(-15, 100, 0);
        michelangelo.penColor("gold");
        michelangelo.down();

        for (int i = 0; i < 5; i++) {
            michelangelo.forward(35);
            michelangelo.right(144);
        }


        for (int i = 0; i < 8; i++) {

            michelangelo.up();

            michelangelo.setPosition(
                    -35 + (i % 3) * 35,
                    -65 + (i / 3) * 30
            );

            michelangelo.down();

            if (i % 2 == 0) {
                michelangelo.dot("red", 10);
            } else {
                michelangelo.dot("yellow", 10);
            }
        }

        michelangelo.hide();
    }
}