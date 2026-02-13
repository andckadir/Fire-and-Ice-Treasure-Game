import com.sun.source.tree.IfTree;
import enigma.console.TextAttributes;
import enigma.core.Enigma;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;
import java.lang.management.RuntimeMXBean;


public class Game {

    //////////////////////////////////
    public static int timeUnit = 90;//
    //////////////////////////////////

    public static enigma.console.Console cnsl = Enigma.getConsole("Fire and Ice", 100, 35, 20, 2);
    //Kullanılan Renkler//
    public static TextAttributes Cyan = new TextAttributes(Color.CYAN);
    public static TextAttributes Green = new TextAttributes(Color.GREEN);
    public static TextAttributes Gray = new TextAttributes(Color.GRAY);
    public static TextAttributes Red = new TextAttributes(Color.decode("#ff3b3b"));
    public static TextAttributes Blue = new TextAttributes(Color.BLUE);
    public static TextAttributes Magenta = new TextAttributes(Color.MAGENTA);
    public static TextAttributes Yellow = new TextAttributes(Color.YELLOW);
    public static TextAttributes Dark_Green = new TextAttributes(Color.decode("#15967a"));

    //Board ile ilgili değişkenler
    File file = new File("maze.txt");
    FileReader fReader = new FileReader(file);
    BufferedReader bReader = new BufferedReader(fReader);
    public static char[][] board = new char[23][53];
    private String line = null;
    public static boolean difficulty=false;
    public static boolean theme=true;
    public static int computerSpeed=4;
    private static String name = null;

    private int counter = 0;
    private static int time = 0;
    public static char wall = '▇';
    private final KeyListener klis;
    public static int keypr = 0;
    public static int rkey;

    public static Queue allComputers;
    public static Queue allIces;
    private Queue allFires;

    public Game() throws InterruptedException, IOException {

        klis = new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (keypr == 0) {
                    keypr = 1;
                    rkey = e.getKeyCode();
                }
            }

            @Override
            public void keyTyped(KeyEvent e) {
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        };
        cnsl.getTextWindow().addKeyListener(klis);

        menu();

        allFires = new Queue(100);
        allIces = new Queue(100);
        allComputers = new Queue(300);

        for (int i = 0; i < 23; i++) {
            line = bReader.readLine();
            for (int j = 0; j < 53; j++) {
                board[i][j] = line.charAt(j);
            }
        }
        bReader.close();

        for (int i = 0; i < 23; i++) {
            for (int j = 0; j < 53; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = wall;
                    cnsl.getTextWindow().output(j, i, wall, Gray);
                }
            }
        }

        Input input = new Input();
        Human human = new Human();


        human.displayScore();
        human.displayIceNumber();
        Computer.displayComputerNumber();
        Computer.displayScore();

        for (int i = 0; i < 10; i++) {
            char inputCurrent = Input.getInput();
            if (inputCurrent == Computer.computer) {
                allComputers.enQueue(new Computer());
                Computer.displayComputerNumber();
            } else if (inputCurrent == Fire.fire) {
                try {
                    allFires.enQueue(new Fire());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            } else if (inputCurrent == Ice.icePackage) {
                Ice.placeIcePackage();
            } else {
                Input.placeTreasure(inputCurrent);
            }
        }

        while (!human.isDead) {
            human.placeHuman();

            displayTime();

            if (counter % 10 == 0) {
                time++;
            }
            if (counter % 20 == 0) {
                char inputCurrent = Input.getInput();
                if (inputCurrent == Computer.computer) {
                    allComputers.enQueue(new Computer());
                    Computer.displayComputerNumber();
                } else if (inputCurrent == Fire.fire) {
                    try {
                        allFires.enQueue(new Fire());
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                } else if (inputCurrent == Ice.icePackage) {
                    Ice.placeIcePackage();
                } else {
                    Input.placeTreasure(inputCurrent);
                }
                counter = 0;
            }
            counter++;
            Thread.sleep(timeUnit);

            //Oyunun işleyişi

            int length = allFires.size();
            for (int i = 0; i < length; i++) {
                Fire temp = (Fire) allFires.peek();
                temp.run();
                if (temp.isFinished) allFires.deQueue();
                else allFires.enQueue(allFires.deQueue());
            }

            length = allIces.size();
            for (int i = 0; i < length; i++) {
                Ice temp = (Ice) allIces.peek();
                temp.run();
                if (temp.isFinished) allIces.deQueue();
                else allIces.enQueue(allIces.deQueue());
            }

            if (counter % computerSpeed == 0) {
                length = allComputers.size();
                for (int i = 0; i < length; i++) {
                    Computer temp = (Computer) allComputers.peek();
                    temp.lifeAction();
                    temp.run();
                    if (temp.isDead) {
                        allComputers.deQueue();
                        human.score += 100;
                        human.displayScore();
                    } else allComputers.enQueue(allComputers.deQueue());
                    Computer.displayComputerNumber();
                }
            }

        }

        displayHighScoreTable(human);
    }

    private void displayTime() {
        cnsl.getTextWindow().setCursorPosition(55, 6);
        cnsl.getTextWindow().output("           ");
        cnsl.getTextWindow().setCursorPosition(55, 6);
        cnsl.getTextWindow().output("Time    :"+ time, Green);
    }

    public static void clear() {
        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < 35; j++) {
                Game.cnsl.getTextWindow().output(i, j, ' ');
            }
        }
    }

    public static void menu() throws IOException, InterruptedException {

        while (true) {
            Game.cnsl.getTextWindow().setCursorPosition(7, 5);
            Game.cnsl.getTextWindow().output("███████╗ ██╗ ██████╗  ███████╗    ", Red);
            Game.cnsl.getTextWindow().setCursorPosition(7, 6);
            Game.cnsl.getTextWindow().output("██╔════╝ ██║ ██╔══██╗ ██╔════╝    ", Red);
            Game.cnsl.getTextWindow().setCursorPosition(7, 7);
            Game.cnsl.getTextWindow().output("█████╗   ██║ ██████╔╝ █████╗      ", Red);
            Game.cnsl.getTextWindow().setCursorPosition(7, 8);
            Game.cnsl.getTextWindow().output("██╔══╝   ██║ ██╔══██╗ ██╔══╝      ", Red);
            Game.cnsl.getTextWindow().setCursorPosition(7, 9);
            Game.cnsl.getTextWindow().output("██║      ██║ ██║  ██║ ███████╗    ", Red);
            Game.cnsl.getTextWindow().setCursorPosition(7, 10);
            Game.cnsl.getTextWindow().output("╚═╝      ╚═╝ ╚═╝  ╚═╝ ╚══════╝    ", Red);

            Game.cnsl.getTextWindow().setCursorPosition(41, 5);
            Game.cnsl.getTextWindow().output(" █████╗  ███╗   ██╗ ██████╗     ", Gray);
            Game.cnsl.getTextWindow().setCursorPosition(41, 6);
            Game.cnsl.getTextWindow().output("██╔══██╗ ████╗  ██║ ██╔══██╗    ", Gray);
            Game.cnsl.getTextWindow().setCursorPosition(41, 7);
            Game.cnsl.getTextWindow().output("███████║ ██╔██╗ ██║ ██║  ██║    ", Gray);
            Game.cnsl.getTextWindow().setCursorPosition(41, 8);
            Game.cnsl.getTextWindow().output("██╔══██║ ██║╚██╗██║ ██║  ██║    ", Gray);
            Game.cnsl.getTextWindow().setCursorPosition(41, 9);
            Game.cnsl.getTextWindow().output("██║  ██║ ██║ ╚████║ ██████╔╝    ", Gray);
            Game.cnsl.getTextWindow().setCursorPosition(41, 10);
            Game.cnsl.getTextWindow().output("╚═╝  ╚═╝ ╚═╝  ╚═══╝ ╚═════╝     ", Gray);

            Game.cnsl.getTextWindow().setCursorPosition(73, 5);
            Game.cnsl.getTextWindow().output("██╗  ██████╗ ███████╗", Cyan);
            Game.cnsl.getTextWindow().setCursorPosition(73, 6);
            Game.cnsl.getTextWindow().output("██║ ██╔════╝ ██╔════╝", Cyan);
            Game.cnsl.getTextWindow().setCursorPosition(73, 7);
            Game.cnsl.getTextWindow().output("██║ ██║      █████╗  ", Cyan);
            Game.cnsl.getTextWindow().setCursorPosition(73, 8);
            Game.cnsl.getTextWindow().output("██║ ██║      ██╔══╝  ", Cyan);
            Game.cnsl.getTextWindow().setCursorPosition(73, 9);
            Game.cnsl.getTextWindow().output("██║ ╚██████╗ ███████╗", Cyan);
            Game.cnsl.getTextWindow().setCursorPosition(73, 10);
            Game.cnsl.getTextWindow().output("╚═╝  ╚═════╝ ╚══════╝", Cyan);


            Game.cnsl.getTextWindow().setCursorPosition(7, 14);
            Game.cnsl.getTextWindow().output("1-PLAY", Green);

            Game.cnsl.getTextWindow().setCursorPosition(7, 16);
            Game.cnsl.getTextWindow().output("2-MODE :", Green);
            if (difficulty){
                Game.cnsl.getTextWindow().output("HARD",Game.Red);
            }
            else {
                Game.cnsl.getTextWindow().output("NORMAL",Game.Green);
            }

            Game.cnsl.getTextWindow().setCursorPosition(7, 18);
            Game.cnsl.getTextWindow().output("3-HIGH SCORE TABLE", Green);

            Game.cnsl.getTextWindow().setCursorPosition(7, 20);
            Game.cnsl.getTextWindow().output("4-THEME :", Green);

            Game.cnsl.getTextWindow().setCursorPosition(7, 22);
            Game.cnsl.getTextWindow().output("5-EXIT", Green);

            Game.cnsl.getTextWindow().setCursorPosition(16,20);
            Game.cnsl.getTextWindow().output(Game.wall,Game.Gray);
            Game.cnsl.getTextWindow().setCursorPosition(18,20);
            Game.cnsl.getTextWindow().output(Fire.fire,Game.Red);
            Game.cnsl.getTextWindow().setCursorPosition(20,20);
            Game.cnsl.getTextWindow().output(Ice.ice,Game.Blue);

            if (keypr == 1) {
                if (rkey == KeyEvent.VK_1) {
                    clear();
                    return;
                }
                if (rkey==KeyEvent.VK_2){
                    Game.cnsl.getTextWindow().setCursorPosition(15, 16);
                    Game.cnsl.getTextWindow().output("       ");
                    difficulty= !difficulty;
                    if (computerSpeed==4)
                        computerSpeed=1;
                    else
                        computerSpeed=4;
                }
                if (rkey == KeyEvent.VK_3) {
                    displayHighScoreTable();
                }
                if (rkey==KeyEvent.VK_4){
                    theme= !theme;
                    Game.cnsl.getTextWindow().setCursorPosition(16,20);
                    Game.cnsl.getTextWindow().output(Game.wall,Game.Gray);
                    Game.cnsl.getTextWindow().setCursorPosition(18,20);
                    Game.cnsl.getTextWindow().output(Fire.fire,Game.Red);
                    Game.cnsl.getTextWindow().setCursorPosition(20,20);
                    Game.cnsl.getTextWindow().output(Ice.ice,Game.Blue);

                    if (theme){
                        Game.wall='▇';
                        Fire.fire='Δ';
                        Ice.ice='❆';
                    }
                    else {
                        Game.wall='#';
                        Fire.fire='-';
                        Ice.ice='+';
                    }

                }
                if (rkey == KeyEvent.VK_5) {
                    System.exit(0);
                }
                keypr = 0;
            }
        }


    }

    public static void gameOver(Human human) throws InterruptedException {
        Game.cnsl.getTextWindow().setCursorPosition(8, 5);
        Game.cnsl.getTextWindow().output(" ██████╗   █████╗  ███╗   ███╗ ███████╗      ██████╗  ██╗   ██╗ ███████╗ ██████╗", Red);
        Game.cnsl.getTextWindow().setCursorPosition(8, 6);
        Game.cnsl.getTextWindow().output("██╔════╝  ██╔══██╗ ████╗ ████║ ██╔════╝     ██╔═══██╗ ██║   ██║ ██╔════╝ ██╔══██╗", Red);
        Game.cnsl.getTextWindow().setCursorPosition(8, 7);
        Game.cnsl.getTextWindow().output("██║  ███╗ ███████║ ██╔████╔██║ █████╗       ██║   ██║ ██║   ██║ █████╗   ██████╔╝", Red);
        Game.cnsl.getTextWindow().setCursorPosition(8, 8);
        Game.cnsl.getTextWindow().output("██║   ██║ ██╔══██║ ██║╚██╔╝██║ ██╔══╝       ██║   ██║ ╚██╗ ██╔╝ ██╔══╝   ██╔══██╗", Red);
        Game.cnsl.getTextWindow().setCursorPosition(8, 9);
        Game.cnsl.getTextWindow().output("╚██████╔╝ ██║  ██║ ██║ ╚═╝ ██║ ███████╗     ╚██████╔╝  ╚████╔╝  ███████╗ ██║  ██║", Red);
        Game.cnsl.getTextWindow().setCursorPosition(8, 10);
        Game.cnsl.getTextWindow().output(" ╚═════╝  ╚═╝  ╚═╝ ╚═╝     ╚═╝ ╚══════╝      ╚═════╝    ╚═══╝   ╚══════╝ ╚═╝  ╚═╝", Red);
        Game.cnsl.getTextWindow().setCursorPosition(42, 22);
        Game.cnsl.getTextWindow().output("Your Score: " +human.score, Green);

        Thread.sleep(2000);
    }

//    public static void reset() throws IOException, InterruptedException {
//
////        board = new char[23][53];
////        line = null;
////        name = null;
////        counter = 0;
////        time = 0;
////        keypr = 0;
////        allComputers = new Queue(100);
////        allIces = new Queue(100);
////        allFires = new Queue(300);
////        theme=true;
////        difficulty=false;
////        computerSpeed=4;
////        new Game();
//    }

    static void displayHighScoreTable(Human human) throws IOException, InterruptedException {
        DoubleLinkedList highScoreTable = new DoubleLinkedList();
        BufferedReader bReader2 = new BufferedReader(new FileReader(new File("highScoreTable.txt")));
        String str = null;
        String name = null;

        int indexOfSpace = -1;
        while ((str = bReader2.readLine()) != null) {
            indexOfSpace = str.indexOf(" ");
            highScoreTable.add(Integer.parseInt(str.substring(0, indexOfSpace)), str.substring(indexOfSpace + 1));
        }
        bReader2.close();

        clear();
        gameOver(human);
        Game.cnsl.getTextWindow().setCursorPosition(42, 25);
        Game.cnsl.getTextWindow().output("Enter your name : ", Game.Green);
        while (true){
            name = Game.cnsl.readLine();
            if (name.length()>0){
                break;
            }
            Game.cnsl.getTextWindow().setCursorPosition(42, 25);
            Game.cnsl.getTextWindow().output("Name can't be null.Enter your name : ", Game.Green);
        }
        BufferedWriter bWriter = new BufferedWriter(new FileWriter(new File("highScoreTable.txt")));
        if (highScoreTable.search(name)) {
            highScoreTable.update(name, human.score);
        } else {
            highScoreTable.add(human.score, name);
        }
        highScoreTable.save(bWriter);
        bWriter.close();
        clear();

        highScoreTable.display();
        Game.cnsl.getTextWindow().setCursorPosition(0,30);
        Game.cnsl.readPassword();
        clear();
//        reset();
    }

    static void displayHighScoreTable() throws IOException, InterruptedException {
        final boolean[] isCanceled = {false};
        final boolean x = true;
        DoubleLinkedList highScoreTable = new DoubleLinkedList();
        BufferedReader bReader2 = new BufferedReader(new FileReader(new File("highScoreTable.txt")));
        String str = null;
        String name = null;

        int indexOfSpace = -1;
        while ((str = bReader2.readLine()) != null) {
            indexOfSpace = str.indexOf(" ");
            highScoreTable.add(Integer.parseInt(str.substring(0, indexOfSpace)), str.substring(indexOfSpace + 1));
        }
        bReader2.close();
        clear();
        highScoreTable.display();
        Game.cnsl.getTextWindow().setCursorPosition(0,30);
        Game.cnsl.readPassword();
        Game.cnsl.getTextWindow().setCursorPosition(0,30);
        clear();
    }
}
