public class CarsAssemble {

    private final int CARS_PER_HOUR_AT_SPEED_ONE = 221;

    public double successRate(int speed){
        if (speed == 10) return 0.77;
        if (speed == 9) return 0.80;
        if (speed >= 5 && speed <= 8) return 0.90;
        return 1.0;
    }

    public double productionRatePerHour(int speed) {
        return (speed * CARS_PER_HOUR_AT_SPEED_ONE * successRate(speed));
    }

    public int workingItemsPerMinute(int speed) {
        return (int) productionRatePerHour(speed) / 60;
    }
}
