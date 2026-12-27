import java.util.Arrays;

class BirdWatcher {
    private final int[] birdsPerDay;
    private static final int[] lastWeekCount = {0, 2, 5, 3, 7, 8, 4};

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return lastWeekCount;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length-1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length-1]++;
    }

    public boolean hasDayWithoutBirds() {
        for(int i : birdsPerDay)
            if (i == 0)
                return true;

        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int totalBirds = 0;
        for(int i = 0; i < numberOfDays && i < birdsPerDay.length ; i++)
            totalBirds += birdsPerDay[i];

        return totalBirds;
    }

    public int getBusyDays() {
        int busyDaysCount = 0;
        for(int i : birdsPerDay)
            if (i >= 5)
                busyDaysCount++;

        return busyDaysCount;
    }
}
