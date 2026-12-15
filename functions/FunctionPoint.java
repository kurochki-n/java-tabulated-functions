package functions;

public class FunctionPoint {
    private double x;
    private double y;

    public FunctionPoint(double x, double y) {
        // this — ссылка на текущий объект
        this.x = x;
        this.y = y;
    }

    public FunctionPoint(FunctionPoint point) {
        x = point.x;
        y = point.y;
    }

    public FunctionPoint() {
        x = 0;
        y = 0;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
    // @Override — аннотация, которая означает для компилятора, что метод переопределяет метод родительского класса Object
    // метод вызывается неявно при System.out.println(point) и при конкатенации со строкой
    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}