import enigma.console.TextAttributes;
import java.util.Random;

public class Input {
    private static TextAttributes color;
    private static Queue inputQueue = new Queue(10);
    private static Random random = new Random();

    public Input() {
        for (int i = 0; i < 10; i++) {
            newInput();
        }

        Game.cnsl.getTextWindow().setCursorPosition(55, 0);
        Game.cnsl.getTextWindow().output("Input", Game.Green);
        for (int i = 0; i < 10; i++) {
            Game.cnsl.getTextWindow().output(55 + i, 1, '<', Game.Green);
            Game.cnsl.getTextWindow().output(55 + i, 3, '<', Game.Green);
        }
        displayInputQueue();
    }

    public static char getInput() {
        char input=(char)inputQueue.deQueue();
        newInput();
        displayInputQueue();
        return input;
    }

    private static void newInput() {
        int number = random.nextInt(1, 31);
        if (number <= 5) inputQueue.enQueue('1');
        else if (number > 5 && number <= 10) inputQueue.enQueue('2');
        else if (number > 10 && number <= 15) inputQueue.enQueue('3');
        else if (number > 15 && number <= 21) inputQueue.enQueue('@');
        else if (number > 21 && number <= 27) inputQueue.enQueue(Fire.fire);
        else inputQueue.enQueue('C');
    }

    private static void displayInputQueue() {
        for (int i = 0; i < 10; i++) {
            if ((char) inputQueue.peek() == '@') color = Game.Cyan;
            else if ((char) inputQueue.peek() == Fire.fire) color = Game.Red;
            else if ((char) inputQueue.peek() == 'C') color = Game.Magenta;
            else color = Game.Yellow;
            Game.cnsl.getTextWindow().output(55 + i, 2, (char) inputQueue.peek(), color);
            inputQueue.enQueue(inputQueue.deQueue());
        }
    }

    public static void placeTreasure(char treasure){
        Point empty=Point.getEmptyPoint();
        Game.board[empty.getPointY()][empty.getPointX()]=treasure;
        Game.cnsl.getTextWindow().output(empty.getPointX(),empty.getPointY(),treasure,Game.Yellow);
    }
}
