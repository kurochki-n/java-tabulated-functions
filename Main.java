import functions.FunctionPoint;
import functions.TabulatedFunction;

public class Main {
    public static void main(String[] args) {
        // ---------------------------------------------------------------
        // 1. Создание функции первым конструктором (по количеству точек)
        // ---------------------------------------------------------------
        System.out.println("=== 1. Конструктор (leftX, rightX, pointsCount): [0; 10], 6 точек ===");
        TabulatedFunction zeroFunction = new TabulatedFunction(0, 10, 6);
        printPoints(zeroFunction);
        System.out.println("Значения y во всех точках равны 0, точки расположены через равные интервалы по x");

        // ---------------------------------------------------------------
        // 2. Создание функции вторым конструктором (по массиву значений)
        // ---------------------------------------------------------------
        System.out.println("\n=== 2. Конструктор (leftX, rightX, values): y = x^2 на [-5; 5], 11 точек ===");
        double[] values = {25, 16, 9, 4, 1, 0, 1, 4, 9, 16, 25};
        TabulatedFunction function = new TabulatedFunction(-5, 5, values);
        printPoints(function);
        System.out.println("Область определения: [" + function.getLeftDomainBorder()
                + "; " + function.getRightDomainBorder() + "]");
        System.out.println("Количество точек: " + function.getPointsCount());

        // ---------------------------------------------------------------
        // 3. getFunctionValue до изменений
        //    -6, 9      - вне области определения;
        //    -4.8, -4.5, -4.2 - три точки в одном интервале [-5; -4];
        //    -5, 0, 5   - узлы и границы; 0.5, 2.5 - внутри интервалов
        // ---------------------------------------------------------------
        double[] testX = {-6, -5, -4.8, -4.5, -4.2, 0, 0.5, 2.5, 5, 6, 9};
        System.out.println("\n=== 3. getFunctionValue ДО изменений ===");
        printValues(function, testX);

        // ---------------------------------------------------------------
        // 4. Добавление точек
        // ---------------------------------------------------------------
        System.out.println("\n=== 4. addPoint: добавление точки (0.5; 0.25) в середину ===");
        System.out.println("Было:");
        printPoints(function);
        function.addPoint(new FunctionPoint(0.5, 0.25));
        System.out.println("Стало:");
        printPoints(function);

        System.out.println("\n=== 5. addPoint: добавление точки (6; 36) в конец ===");
        System.out.println("Было:");
        printPoints(function);
        function.addPoint(new FunctionPoint(6, 36));
        System.out.println("Стало:");
        printPoints(function);

        // ---------------------------------------------------------------
        // 6. Удаление точек
        // ---------------------------------------------------------------
        System.out.println("\n=== 6. deletePoint: удаление точки с индексом 4 ===");
        System.out.println("Удаляется точка: " + function.getPoint(4));
        System.out.println("Было:");
        printPoints(function);
        function.deletePoint(4);
        System.out.println("Стало:");
        printPoints(function);

        System.out.println("\n=== 7. deletePoint: удаление точки с индексом 0 ===");
        System.out.println("Удаляется точка: " + function.getPoint(0));
        System.out.println("Было:");
        printPoints(function);
        function.deletePoint(0);
        System.out.println("Стало:");
        printPoints(function);

        // ---------------------------------------------------------------
        // 8. Замена точки: допустимая и недопустимая
        // ---------------------------------------------------------------
        System.out.println("\n=== 8. setPoint: замена точки с индексом 2 на (-2.5; 6.25) ===");
        System.out.println("Соседи: " + function.getPoint(1) + " и " + function.getPoint(3)
                + ", x = -2.5 между ними - замена допустима");
        System.out.println("Было:");
        printPoints(function);
        function.setPoint(2, new FunctionPoint(-2.5, 6.25));
        System.out.println("Стало:");
        printPoints(function);

        System.out.println("\n=== 9. setPoint: попытка заменить точку с индексом 2 на (-10; 100) ===");
        System.out.println("x = -10 левее соседа " + function.getPoint(1) + " - замена должна быть отклонена");
        System.out.println("Было:");
        printPoints(function);
        function.setPoint(2, new FunctionPoint(-10, 100));
        System.out.println("Стало:");
        printPoints(function);

        // ---------------------------------------------------------------
        // 10. setPointX / setPointY: допустимое и недопустимое изменение
        // ---------------------------------------------------------------
        System.out.println("\n=== 10. setPointX: попытка поменять x точки с индексом 2 на 0.5 ===");
        System.out.println("x = 0.5 правее соседа " + function.getPoint(3) + " - изменение должно быть отклонено");
        System.out.println("Было:");
        printPoints(function);
        function.setPointX(2, 0.5);
        System.out.println("Стало:");
        printPoints(function);

        System.out.println("\n=== 11. setPointX и setPointY: точка с индексом 0 -> x = -3.5, y = 12.25 ===");
        System.out.println("Было:");
        printPoints(function);
        function.setPointX(0, -3.5);
        function.setPointY(0, 12.25);
        System.out.println("Стало:");
        printPoints(function);
        System.out.println("getPointX(0) = " + function.getPointX(0) + ", getPointY(0) = " + function.getPointY(0));

        // ---------------------------------------------------------------
        // 12. getFunctionValue после изменений
        // ---------------------------------------------------------------
        System.out.println("\n=== 12. getFunctionValue ПОСЛЕ изменений ===");
        System.out.println("Область определения: [" + function.getLeftDomainBorder()
                + "; " + function.getRightDomainBorder() + "]");
        printValues(function, testX);
    }

    // Выводит все точки табулированной функции (по одной в строке, через toString точки)
    private static void printPoints(TabulatedFunction function) {
        for (int i = 0; i < function.getPointsCount(); i++) {
            System.out.println("  [" + i + "] " + function.getPoint(i));
        }
    }

    // Выводит значения функции в заданных точках; вне области определения - "не определено"
    private static void printValues(TabulatedFunction function, double[] xs) {
        for (double x : xs) {
            double value = function.getFunctionValue(x);
            if (Double.isNaN(value)) {
                System.out.printf("  f(%.3f): не определено%n", x);
            } else {
                System.out.printf("  f(%.3f) = %.3f%n", x, value);
            }
        }
    }
}