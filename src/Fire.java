public class Fire {
    private Queue firePointsQueue;//ateş noktalarını tutar
    private Queue fireSidePointsQueue;//ateşe komşu noktaları tutar(boş olan noktaları)
    private int second = 0;
    private boolean isFull = false;
    public boolean isFinished = false;
    public static char fire = 'Δ';

    public Fire() throws InterruptedException {
        firePointsQueue = new Queue(50);
        fireSidePointsQueue = new Queue(100);
        Point empty;
        empty = Point.getEmptyPoint();
        Game.board[empty.getPointY()][empty.getPointX()] = fire;
        Game.cnsl.getTextWindow().output(empty.getPointX(), empty.getPointY(), fire, Game.Red);
        firePointsQueue.enQueue(empty);
        if (Game.board[empty.getPointY()][empty.getPointX() + 1] == ' ') {
            fireSidePointsQueue.enQueue(new Point(empty.getPointX() + 1, empty.getPointY()));
            Game.board[empty.getPointY()][empty.getPointX() + 1] = 'N';
        }
        if (Game.board[empty.getPointY()][empty.getPointX() - 1] == ' ') {
            fireSidePointsQueue.enQueue(new Point(empty.getPointX() - 1, empty.getPointY()));
            Game.board[empty.getPointY()][empty.getPointX() - 1] = 'N';
        }
        if (Game.board[empty.getPointY() + 1][empty.getPointX()] == ' ') {
            fireSidePointsQueue.enQueue(new Point(empty.getPointX(), empty.getPointY() + 1));
            Game.board[empty.getPointY() + 1][empty.getPointX()] = 'N';
        }
        if (Game.board[empty.getPointY() - 1][empty.getPointX()] == ' ') {
            fireSidePointsQueue.enQueue(new Point(empty.getPointX(), empty.getPointY() - 1));
            Game.board[empty.getPointY() - 1][empty.getPointX()] = 'N';
        }
    }

    public void run() {

        if (!firePointsQueue.isFull() && !isFull) {
            spread();
            if (firePointsQueue.isFull()) isFull = true;
        } else if (second >= 101 && (!firePointsQueue.isEmpty() || isFull)) {
            delete();
        }
        if (firePointsQueue.isEmpty()) {
            while (!fireSidePointsQueue.isEmpty()) {
                Point x = (Point) fireSidePointsQueue.deQueue();
                if (Game.board[x.getPointY()][x.getPointX()] == 'N')
                    Game.board[x.getPointY()][x.getPointX()] = ' ';
            }
        }

        if (firePointsQueue.isEmpty()) {
            firePointsQueue = null;
            fireSidePointsQueue = null;
            isFinished = true;
        }
        second++;
    }

    private void spread() {
        Point temp = null;
        if (!fireSidePointsQueue.isEmpty()) {
            temp = (Point) fireSidePointsQueue.deQueue();
        }
        if (temp != null && (Game.board[temp.getPointY()][temp.getPointX()] == ' ' || Game.board[temp.getPointY()][temp.getPointX()] == 'N')) {
            firePointsQueue.enQueue(temp);
            Game.board[temp.getPointY()][temp.getPointX()] = fire;
            Game.cnsl.getTextWindow().output(temp.getPointX(), temp.getPointY(), fire, Game.Red);
        }
        if (temp != null && Game.board[temp.getPointY()][temp.getPointX() + 1] == ' ') {
            Game.board[temp.getPointY()][temp.getPointX() + 1] = 'N';
            fireSidePointsQueue.enQueue(new Point(temp.getPointX() + 1, temp.getPointY()));
        }
        if (temp != null && Game.board[temp.getPointY()][temp.getPointX() - 1] == ' ') {
            Game.board[temp.getPointY()][temp.getPointX() - 1] = 'N';
            fireSidePointsQueue.enQueue(new Point(temp.getPointX() - 1, temp.getPointY()));
        }
        if (temp != null && Game.board[temp.getPointY() + 1][temp.getPointX()] == ' ') {
            Game.board[temp.getPointY() + 1][temp.getPointX()] = 'N';
            fireSidePointsQueue.enQueue(new Point(temp.getPointX(), temp.getPointY() + 1));
        }
        if (temp != null && Game.board[temp.getPointY() - 1][temp.getPointX()] == ' ') {
            Game.board[temp.getPointY() - 1][temp.getPointX()] = 'N';
            fireSidePointsQueue.enQueue(new Point(temp.getPointX(), temp.getPointY() - 1));
        }
        if (fireSidePointsQueue.isEmpty()) {
            isFull = true;
        }
    }


    private void delete() {
        Point p = (Point) firePointsQueue.deQueue();
        Game.board[p.getPointY()][p.getPointX()] = ' ';
        Game.cnsl.getTextWindow().output(p.getPointX(), p.getPointY(), ' ');
    }
}
