public class Ice {
    public static char ice = '❆';
    public static final char icePackage = '@';
    private int directionX = Human.directionX;
    private int directionY = Human.directionY;
    private boolean isFull = false;
    private boolean canBeReversed = false;
    public boolean isFinished = false;
    private int second;
    private Stack neighbourPoints;
    private Queue icePoints;

    public Ice() {
        neighbourPoints = new Stack(150);
        icePoints = new Queue(25);
        if (Game.board[Human.y - directionY][Human.x + directionX] == ' ') {
            second = 0;

            Point empty = new Point(Human.x + Human.directionX, Human.y - Human.directionY);
            icePoints.enQueue(empty);
            Game.board[empty.getPointY()][empty.getPointX()] = ice;
            Game.cnsl.getTextWindow().output(empty.getPointX(), empty.getPointY(), ice, Game.Blue);
            if (Game.board[empty.getPointY() + directionY][empty.getPointX() - directionX] == ' ' || Game.board[empty.getPointY() + directionY][empty.getPointX() - directionX] == 'N')
                neighbourPoints.push(new Point(empty.getPointX() - directionX, empty.getPointY() + directionY));
            if (Game.board[empty.getPointY() - directionX][empty.getPointX() + directionY] == ' ' || Game.board[empty.getPointY() - directionX][empty.getPointX() + directionY] == 'N')
                neighbourPoints.push(new Point(empty.getPointX() + directionY, empty.getPointY() - directionX));
            if (Game.board[empty.getPointY() + directionX][empty.getPointX() - directionY] == ' ' || Game.board[empty.getPointY() + directionX][empty.getPointX() - directionY] == 'N')
                neighbourPoints.push(new Point(empty.getPointX() - directionY, empty.getPointY() + directionX));
            if (Game.board[empty.getPointY() - directionY][empty.getPointX() + directionX] == ' ' || Game.board[empty.getPointY() - directionY][empty.getPointX() + directionX] == 'N')
                neighbourPoints.push(new Point(empty.getPointX() + directionX, empty.getPointY() - directionY));
        } else {
            isFull = true;
            isFinished = true;
        }
    }


    public void run() {
        if (!icePoints.isFull() && !isFull) {
            spread();
        } else if (second > 101 && !icePoints.isEmpty() && isFull) {
            delete();
        }
        second++;
    }

    private void spread() {
//        control();
        Point temp = (Point) neighbourPoints.pop();
        try {
            if (Game.board[temp.getPointY()][temp.getPointX()] == ' ' || Game.board[temp.getPointY()][temp.getPointX()] == 'N') {
                icePoints.enQueue(temp);
                Game.board[temp.getPointY()][temp.getPointX()] = ice;
                Game.cnsl.getTextWindow().output(temp.getPointX(), temp.getPointY(), ice, Game.Blue);
            }
            if (!isFull && Game.board[temp.getPointY() + directionY][temp.getPointX() - directionX] == ' ' || Game.board[temp.getPointY() + directionY][temp.getPointX() - directionX] == 'N')
                neighbourPoints.push(new Point(temp.getPointX() - directionX, temp.getPointY() + directionY));
            if (!isFull &&Game.board[temp.getPointY() - directionX][temp.getPointX() + directionY] == ' ' || Game.board[temp.getPointY() - directionX][temp.getPointX() + directionY] == 'N')
                neighbourPoints.push(new Point(temp.getPointX() + directionY, temp.getPointY() - directionX));
            if (!isFull &&Game.board[temp.getPointY() + directionX][temp.getPointX() - directionY] == ' ' || Game.board[temp.getPointY() + directionX][temp.getPointX() - directionY] == 'N')
                neighbourPoints.push(new Point(temp.getPointX() - directionY, temp.getPointY() + directionX));
            if (!isFull &&Game.board[temp.getPointY() - directionY][temp.getPointX() + directionX] == ' ' || Game.board[temp.getPointY() - directionY][temp.getPointX() + directionX] == 'N')
                neighbourPoints.push(new Point(temp.getPointX() + directionX, temp.getPointY() - directionY));
            if (Game.board[temp.getPointY() - directionY][temp.getPointX() + directionX] == 'P') {
                isFull = true;
            }
            if (icePoints.isFull() || (Game.board[temp.getPointY()][temp.getPointX() - 1] != 'P' && neighbourPoints.isEmpty())) {
                isFull = true;
            }

        }catch (NullPointerException n){
            isFull=true;
        }




    }

    private void delete() {
        Point p = (Point) icePoints.deQueue();
        Game.board[p.getPointY()][p.getPointX()] = ' ';
        Game.cnsl.getTextWindow().output(p.getPointX(), p.getPointY(), ' ');
        Game.cnsl.getTextWindow().output(p.getPointX(), p.getPointY(), ' ');
    }

    public static void placeIcePackage(){
        Point empty=Point.getEmptyPoint();
        Game.board[empty.getPointY()][empty.getPointX()]=icePackage;
        Game.cnsl.getTextWindow().output(empty.getPointX(),empty.getPointY(),icePackage,Game.Cyan);
    }

//    public void control(){
//        boolean isFull=true;
//        Point temp;
//        Stack tempStack=new Stack(icePoints.size());
//        while (!icePoints.isEmpty()){
//            temp=(Point) icePoints.peek();
//            if (Game.board[temp.getPointY()+1][temp.getPointX()]==' ' ||Game.board[temp.getPointY()+1][temp.getPointX()]=='N'||
//                    Game.board[temp.getPointY()-1][temp.getPointX()]==' '||Game.board[temp.getPointY()-1][temp.getPointX()]=='N'||
//                    Game.board[temp.getPointY()][temp.getPointX()+1]==' '||Game.board[temp.getPointY()][temp.getPointX()]=='N'||
//                    Game.board[temp.getPointY()][temp.getPointX()]==' '||Game.board[temp.getPointY()][temp.getPointX()]=='N')
//        }
//    }
}








