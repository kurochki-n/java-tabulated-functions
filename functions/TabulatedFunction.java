package functions;

public class TabulatedFunction {
    private FunctionPoint[] points;
    private int pointsCount;
    private static final double EPS = 1e-9;

    public TabulatedFunction(double leftX, double rightX, int pointsCount) {
        points = new FunctionPoint[pointsCount];
        this.pointsCount = pointsCount;

        if (pointsCount == 1) {
            // проверяем длину 1 отдельно, чтобы не было деления на ноль в подсчете шага
            points[0] = new FunctionPoint(leftX, 0);
            return;
        }

        for (int i = 0; i < pointsCount - 1; i++) {
            points[i] = new FunctionPoint(leftX + i * (rightX - leftX) / (pointsCount - 1), 0);
            // (rightX - leftX) / (pointsCount - 1) — шаг, с которым распределены х
        }
        points[pointsCount - 1] = new FunctionPoint(rightX, 0);
    }

    public TabulatedFunction(double leftX, double rightX, double[] values) {
        points = new FunctionPoint[values.length];
        this.pointsCount = values.length;

        if (values.length == 1) {
            // проверяем длину 1 отдельно, чтобы не было деления на ноль в подсчете шага
            points[0] = new FunctionPoint(leftX, values[0]);
            return;
        }

        for (int i = 0; i < values.length - 1; i++) {
            points[i] = new FunctionPoint(leftX + i * (rightX - leftX) / (values.length - 1), values[i]);
            // (rightX - leftX) / (values.length - 1) — шаг, с которым распределены х
        }
        points[values.length - 1] = new FunctionPoint(rightX, values[values.length - 1]);
    }

    public double getLeftDomainBorder() {
        return points[0].getX();
    }

    public double getRightDomainBorder() {
        return points[pointsCount - 1].getX();
    }

    public double getFunctionValue(double x) {
        if (pointsCount == 1) {
            if (Math.abs(x - points[0].getX()) < EPS) {
                return points[0].getY();
            }
            return Double.NaN;
        }

        if (x < getLeftDomainBorder() || x > getRightDomainBorder()) {
            // точка не входит в область определения
            return Double.NaN;
        }

        for (int i = 0; i < pointsCount - 1; i++) {
            if (x >= points[i].getX() && x <= points[i + 1].getX()) {
                // если точка находится между двумя точками из области определения

                // левая точка
                double x1 = points[i].getX();
                double y1 = points[i].getY();

                // правая точка
                double x2 = points[i + 1].getX();
                double y2 = points[i + 1].getY();

                // применяем линейную интерполяцию: функция между точками считается прямой
                return y1 + (x - x1) * (y2 - y1) / (x2 - x1);
            }
        }

        return Double.NaN;
    }

    public int getPointsCount() {
        return pointsCount;
    }

    public FunctionPoint getPoint(int index) {
        // возвращаем копию точки для обеспечения инкапсуляции
        return new FunctionPoint(points[index]);
    }

    private boolean checkNewX(int index, double x) {
        // проверяет, лежит ли координата x задаваемой точки внутри
        // интервала, определяемого значениями соседних точек
        // табулированной функции

        if (pointsCount == 1) {
            return true;
        }

        if (index == 0) {
            return (x < points[1].getX());
        } else if (index == pointsCount - 1) {
            return (x > points[pointsCount - 2].getX());
        } else {
            return (x > points[index - 1].getX()) && (x < points[index + 1].getX());
        }
    }

    public void setPoint(int index, FunctionPoint point) {
        // выполняем замену точки, если координата x задаваемой точки лежит внутри
        // интервала, определяемого значениями соседних точек табулированной функции
        if (checkNewX(index, point.getX())) {
            // сохраняем копию точки для обеспечения инкапсуляции
            points[index] = new FunctionPoint(point);
        }
    }

    public double getPointX(int index) {
        return points[index].getX();
    }

    public void setPointX(int index, double x) {
        // выполняем замену точки, если координата x задаваемой точки лежит внутри
        // интервала, определяемого значениями соседних точек табулированной функции
        if (checkNewX(index, x)) {
            points[index].setX(x);
        }
    }

    public double getPointY(int index) {
        return points[index].getY();
    }

    public void setPointY(int index, double y) {
        points[index].setY(y);
    }

    public void deletePoint(int index) {
        // все элементы после удаляемого сдвигаем на одну позицию влево с помощью копирования
        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        pointsCount--;
        points[pointsCount] = null;
    }

    public void addPoint(FunctionPoint point) {
        int insertIndex = 0;

        // ищем позицию для вставки новой точки
        while (insertIndex < pointsCount && points[insertIndex].getX() < point.getX()) {
            insertIndex++;
        }

        // не добавляем точку, если точка с таким x уже есть
        if (insertIndex < pointsCount && Math.abs(points[insertIndex].getX() - point.getX()) < EPS) {
            return;
        }

        // если в массиве нет свободного места
        if (pointsCount == points.length) {
            int newLength;

            if (points.length == 0) {
                newLength = 1;
            } else {
                newLength = points.length * 2;
            }

            // создаем новый массив с удвоенной длиной
            FunctionPoint[] newPoints = new FunctionPoint[newLength];
            // копируем старые элементы массива
            System.arraycopy(points, 0, newPoints, 0, pointsCount);
            points = newPoints;
        }

        // сдвигаем все элементы после вставляемого вправо
        System.arraycopy(points, insertIndex, points, insertIndex + 1, pointsCount - insertIndex);
        // вставляем новый элемент
        points[insertIndex] = new FunctionPoint(point);
        pointsCount++;
    }
}