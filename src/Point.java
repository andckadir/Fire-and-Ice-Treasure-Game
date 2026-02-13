import java.util.Random;

public class Point {
    private static Random random=new Random();
    private int pointX;
    private int pointY;
    public Point(int x,int y){
        this.pointX=x;
        this.pointY=y;
    }

    public void setPointX(int x) {
        this.pointX = x;
    }

    public void setPointY(int y) {
        this.pointY = y;
    }

    public int getPointX(){
        return this.pointX;
    }
    public int getPointY(){
        return this.pointY;
    }

    public static Point getEmptyPoint(){
        Point point;
        int x;
        int y;
        while (true) {
            y = random.nextInt(1, 22);
            x = random.nextInt(1, 52);
            if (Game.board[y][x]==' ') break;
        }
        point=new Point(x,y);
        return point;
    }
}
