public class Race {
    static final int RACE_DURATION_HOURS = 24;
    String leader;
    int distance = 0;

    public void getLeader(int speed, String name) {
        int currentDistance = speed * RACE_DURATION_HOURS;
        if (currentDistance > distance) {
            distance = currentDistance;
            leader = name;
        }
    }
}
