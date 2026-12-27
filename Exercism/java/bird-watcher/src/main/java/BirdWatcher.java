import java.util.stream.IntStream;

class BirdWatcher {
    private final int[] birdsPerDay;
    private static final int[] lastWeekBirdsCount = { 0, 2, 5, 3, 7, 8, 4 };

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();

    }

    public static int[] getLastWeek() {

        return lastWeekBirdsCount;

    }

    public int getToday() {
        return this.birdsPerDay[this.birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        this.birdsPerDay[this.birdsPerDay.length - 1]++;

    }

    public boolean hasDayWithoutBirds() {
        return IntStream.of(this.birdsPerDay).anyMatch(count -> count == 0);
    }

    public int getCountForFirstDays(int numberOfDays) {
        int sum = 0;
        for (int i = 0; i < numberOfDays; i++) {
            if (numberOfDays > this.birdsPerDay.length) {
                numberOfDays = this.birdsPerDay.length;
            }
            sum += this.birdsPerDay[i];
        }
        return sum;
    }

    public int getBusyDays() {
        int numberOfBusyDays = 0;
        for (int num : this.birdsPerDay) {
            if (num >= 5) {
                numberOfBusyDays++;
            }

        }
        return numberOfBusyDays;

    }
}
