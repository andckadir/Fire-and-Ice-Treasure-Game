import enigma.console.TextAttributes;
import java.awt.*;

public class Computer {
    private final TextAttributes Magenta = new TextAttributes(Color.MAGENTA);
    public static final char computer = 'C';
    private int x;
    private int y;
    public int life = 1000;
    private static int score=0;
    public boolean isDead=false;
    boolean atAimX=false;
    boolean atAimY=false;

    public Computer() {
        Point emptyPoint = Point.getEmptyPoint();
        this.x = emptyPoint.getPointX();
        this.y = emptyPoint.getPointY();
        Game.board[y][x] = computer;
        Game.cnsl.getTextWindow().output(x, y, computer, Magenta);
    }

    public void run() {
        place();
    }

    private void clearComputerPosition() {
        Game.cnsl.getTextWindow().output(x, y, ' ');
        Game.board[y][x] = ' ';
    }

    public static void displayComputerNumber(){
        Game.cnsl.getTextWindow().setCursorPosition(55, 20);
        Game.cnsl.getTextWindow().output("              ");
        Game.cnsl.getTextWindow().setCursorPosition(55, 20);
        Game.cnsl.getTextWindow().output("C.Robots:" + Game.allComputers.size() ,Game.Green);
    }

    public void scoreAction(int x,int y){
        switch (Game.board[y][x]){
            case '1':
                score+=9;
                break;
            case '2':
                score+=30;
                break;
            case '3':
                score+=90;
        }
        displayScore();
    }

    public static void displayScore(){
        Game.cnsl.getTextWindow().setCursorPosition(55, 18);
        Game.cnsl.getTextWindow().output("              ");
        Game.cnsl.getTextWindow().setCursorPosition(55, 18);
        Game.cnsl.getTextWindow().output("C.Score :"+ score,Game.Green);
    }

    public void lifeAction() {
        if (Game.board[y+1][x]==Ice.ice){
            life-=50;
        }
        if (Game.board[y-1][x]==Ice.ice){
            life-=50;
        }
        if (Game.board[y][x-1]==Ice.ice){
            life-=50;
        }
        if (Game.board[y][x+1]==Ice.ice){
            life-=50;
        }
        if (life<=0){
            isDead=true;
        }
    }

    private void place(){
        int distance=99999999;
        int aimX=1;
        int aimY=1;
        for (int i = 0; i < 23; i++) {
            for (int j = 0; j < 53; j++) {
                if (Game.board[i][j]=='1' || Game.board[i][j]=='2' || Game.board[i][j]=='3'){
                    if (Math.abs(this.x-j)*Math.abs(this.x-j)+Math.abs(this.y-i)*Math.abs(this.y-i)<distance){
                        distance=Math.abs(this.x-j)*Math.abs(this.x-j)+Math.abs(this.y-i)*Math.abs(this.y-i);
                        aimX=j;
                        aimY=i;
                    }
                }
            }
        }

        clearComputerPosition();

        if (!atAimX && x<aimX && x<51 && Game.board[y][x + 1] != Game.wall && Game.board[y][x + 1] != Fire.fire && Game.board[y][x + 1] != Ice.ice &&
                Game.board[y][x + 1] != Human.human && Game.board[y][x + 1] != computer && Game.board[y][x + 1] != Ice.icePackage){
            scoreAction(x+1,y);
            x++;
        }
        else if (!atAimX && x>aimX && x > 1 && Game.board[y][x - 1] != Game.wall && Game.board[y][x - 1] != Fire.fire && Game.board[y][x - 1] != Ice.ice &&
               Game.board[y][x - 1] != Human.human && Game.board[y][x - 1] != computer && Game.board[y][x - 1] != Ice.icePackage){
            scoreAction(x-1,y);
            x--;
        }
        else if (!atAimY && y> aimY && y > 1 && Game.board[y - 1][x] != Game.wall && Game.board[y - 1][x] != Fire.fire && Game.board[y - 1][x] != Ice.ice &&
                Game.board[y - 1][x] != Human.human && Game.board[y - 1][x] != computer && Game.board[y - 1][x] != Ice.icePackage){
            scoreAction(x,y-1);
            y--;
        }
        else if (!atAimY && y<aimY && y < 21 && Game.board[y + 1][x] != Game.wall && Game.board[y + 1][x] != Fire.fire && Game.board[y + 1][x] != Ice.ice &&
                Game.board[y + 1][x] != Human.human && Game.board[y + 1][x] != computer && Game.board[y + 1][x] != Ice.icePackage){
            scoreAction(x,y+1);
            y++;
        }

        Game.board[y][x] = computer;
        Game.cnsl.getTextWindow().output(x, y, computer, Magenta);
        if (aimX==this.x)
            atAimX=true;
        else
            atAimX=false;
        if (aimY==this.y)
            atAimY=true;
        else
            atAimY=false;
        if (isDead){
            clearComputerPosition();
        }

    }
}
