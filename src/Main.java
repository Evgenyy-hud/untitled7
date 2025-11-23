import java.util.Arrays;

class Point {
    static double limit = 100;

    double x, y;
    boolean visible;
    String name;

    void move(double dx, double dy){
        x += dx;
        y += dy;
    }
    boolean moveWithLimit (double dx, double dy){
        double dist = Math.sqrt((x + dx) * (x + dx) + (y + dy) + (y + dy));
        if(dist <= limit) {
            x += dx;
            y += dy;
            return true;
        }
        else return false;
    }
    double distance() {



        return Math.sqrt(x * x + y * y);
    }
    void print() {
        System.out.printf("%s (%.3g:%.3g) %b dist=%.3g\n",
                name, x, y, visible, distance());
    }
    static void sort(Point []d){
        Point c;//пузырьковая сортировка
        for(int k = 1; k<=d.length-1; ++k)//сколько проходов должно быть
            for(int i = 0; i<d.length-1; ++i){//фактическое сравнение
                if (d[i].distance() > d[i+1].distance()) {
                    c = d[i];
                    d[i] = d[i+1];
                    d[i+1] = c;
                }
            }
    }
}

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point();
        p1.name="A1";
        p1.move(3.2, 7);
        //p1.print();
        System.out.println(p1.moveWithLimit(15,17));
        // p1.print();

        Point p2 = new Point();
        p2.name = "A2";
        p2.move(3,5);

        // p2.print();
        System.out.println(p2.moveWithLimit(25,37));
        System.out.println(p2.moveWithLimit(21,34));
        System.out.println(p2.moveWithLimit(15,17));
        //p2.print();

        Point p3 = new Point();
        p3.name = "A3";
        p3.move(2,4);

        Point []data = new Point[] {p1, p2, p3};
        Point.sort(data);
        for(var pi : data) pi.print();

    }
}