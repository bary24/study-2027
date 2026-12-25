import java.util.Map;

public class CarsAssemble {

    private double getSuccessRate(int speed) {

        if (speed >= 1 && speed <= 4)
            return 1.0;
        if (speed >= 5 && speed <= 8)
            return 0.8;
        if (speed >= 9 && speed <= 10)
            return 0.77;
        return 0;

    }

    public double productionRatePerHour(int speed) {
        Map<Integer, Double> successRatePerSpeed = Map.of(
                1, 1.0,
                2, 1.0,
                3, 1.0,
                4, 1.0,
                5, 0.9,
                6, 0.9,
                7, 0.9,
                8, 0.9,
                9, 0.8,
                10, 0.77);
        if (speed == 0) {
            return 0;
        }

        Double successRate = successRatePerSpeed.get(speed);
        return successRate * speed * 221;

    }

    public int workingItemsPerMinute(int speed) {
        return (int) productionRatePerHour(speed) / 60;

    }

    public static void main(String[] args) {
        CarsAssemble carsAssemble = new CarsAssemble();
        System.out.println(carsAssemble.getSuccessRate(1));
        System.out.println(carsAssemble.getSuccessRate(8));
    }
}
