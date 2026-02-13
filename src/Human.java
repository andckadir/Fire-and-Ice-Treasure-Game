import enigma.console.TextAttributes;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Human {
    private TextAttributes Green = new TextAttributes(Color.GREEN);
    public static char human = 'P';
    public static int x;
    public static int y;
    public static int directionX;
    public static int directionY;
    public int life = 1000;
    public int iceNumber=0;
    public int score=0;
    public boolean isDead=false;


    public Human() {
        Point emptyPoint = Point.getEmptyPoint();
        this.x = emptyPoint.getPointX();
        this.y = emptyPoint.getPointY();
        Game.board[y][x] = human;
        Game.cnsl.getTextWindow().output(x, y, human, Green);
    }

    private void clearHumanPosition() {
        Game.board[y][x] = ' ';
        Game.cnsl.getTextWindow().output(x, y, ' ');
    }

    public void placeHuman() {
        if (Game.keypr == 1) {
            if (Game.rkey == KeyEvent.VK_RIGHT && x < 51 && ((Game.board[y][x + 1] != Game.wall && Game.board[y][x + 1] != Fire.fire && Game.board[y][x + 1] != Ice.ice && Game.board[y][x + 1] != Computer.computer))) {
                clearHumanPosition();
                directionX = 1;
                directionY = 0;
                scoreAction(x+1,y);
                x++;
               iceNumberAction();
            } else if (Game.rkey == KeyEvent.VK_LEFT && x > 1 && ((Game.board[y][x - 1] != Game.wall && Game.board[y][x - 1] != Fire.fire && Game.board[y][x - 1] !=Ice.ice && Game.board[y][x - 1] !=Computer.computer))) {
                clearHumanPosition();
                directionX = -1;
                directionY = 0;
                scoreAction(x-1,y);
                x--;
                iceNumberAction();
            } else if (Game.rkey == KeyEvent.VK_UP && y > 1 && ((Game.board[y - 1][x] != Game.wall && Game.board[y - 1][x] != Fire.fire && Game.board[y - 1][x] != Ice.ice && Game.board[y - 1][x] != Computer.computer))) {
                clearHumanPosition();
                directionX = 0;
                directionY = +1;
                scoreAction(x,y-1);
                y--;
                iceNumberAction();
            } else if (Game.rkey == KeyEvent.VK_DOWN && y < 21 && ( (Game.board[y + 1][x] != Game.wall && Game.board[y + 1][x] != Fire.fire && Game.board[y + 1][x] != Ice.ice && Game.board[y + 1][x] != Computer.computer))) {
                clearHumanPosition();
                directionX = 0;
                directionY = -1;
                scoreAction(x,y+1);
                y++;
                iceNumberAction();
            } else if (Game.rkey == KeyEvent.VK_ESCAPE) {
                System.exit(0);
            } else if (Game.rkey == KeyEvent.VK_SPACE && (Game.board[y + directionY][x + directionX] == ' ' || Game.board[y + directionY][x + directionX] == 'N') && iceNumber>0) {
                Game.allIces.enQueue(new Ice());
                iceNumber--;
                displayIceNumber();
            } else if (Game.rkey == KeyEvent.VK_PAUSE) {
                Game.cnsl.getTextWindow().setCursorPosition(8, 25);
                Game.cnsl.getTextWindow().output("Game is paused,Press enter to continue  ", Game.Green);
                Game.cnsl.readLine();
                Game.cnsl.getTextWindow().setCursorPosition(8, 25);
                Game.cnsl.getTextWindow().output("                                                                                                                               ");

            }

            Game.board[y][x] = human;

            Game.cnsl.getTextWindow().output(x, y, human, Green);
            Game.keypr = 0;
        }
        lifeAction();
    }

    public void scoreAction(int x,int y){
        switch (Game.board[y][x]){
            case '1':
                score+=3;
                break;
            case '2':
                score+=10;
                break;
            case '3':
                score+=30;
        }
        displayScore();
    }

    public void displayScore(){
        Game.cnsl.getTextWindow().setCursorPosition(55, 10);
        Game.cnsl.getTextWindow().output("              ");
        Game.cnsl.getTextWindow().setCursorPosition(55, 10);
        Game.cnsl.getTextWindow().output("P.Score :"+String.valueOf(score),Green);
    }

    private void lifeAction() {
        if (Game.board[y+1][x]==Computer.computer){
            life-=50;
        }
        if (Game.board[y-1][x]==Computer.computer){
            life-=50;
        }
        if (Game.board[y][x+1]==Computer.computer){
            life-=50;
        }
        if (Game.board[y][x-1]==Computer.computer){
            life-=50;
        }
        if (Game.board[y+1][x]==Fire.fire){
            life--;
        }
        if (Game.board[y-1][x]==Fire.fire){
            life--;
        }
        if (Game.board[y][x+1]==Fire.fire ){
            life--;
        }
        if (Game.board[y][x-1]==Fire.fire){
            life--;
        }
        displayLife();
        if (life<=0) isDead=true;
    }

    public void displayLife() {
        Game.cnsl.getTextWindow().setCursorPosition(55, 12);
        Game.cnsl.getTextWindow().output("              ");
        Game.cnsl.getTextWindow().setCursorPosition(55, 12);
        Game.cnsl.getTextWindow().output("P.Life  :"+String.valueOf(life),Green);
    }

    public void iceNumberAction(){
        if (Game.board[y][x]==Ice.icePackage){
            iceNumber++;
            displayIceNumber();
        }
    }

    public void displayIceNumber(){
        Game.cnsl.getTextWindow().setCursorPosition(55, 14);
        Game.cnsl.getTextWindow().output("              ");
        Game.cnsl.getTextWindow().setCursorPosition(55, 14);
        Game.cnsl.getTextWindow().output("P.Ice   :"+String.valueOf(iceNumber),Green);
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public int getDirectionX() {
        return directionX;
    }

    public int getDirectionY() {
        return directionY;
    }

    public void setY(int y) {
        this.y = y;
    }
}
