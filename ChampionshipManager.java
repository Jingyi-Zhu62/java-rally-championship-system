import java.util.*;

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();

    public static int totalDrivers = 0;
    public static int totalRaces = 0;

    private ChampionshipManager() {}

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    public List<Driver> getDriverStandings() {
        drivers.sort((a, b) -> b.getPoints() - a.getPoints());
        return drivers;
    }

    public static Driver getLeadingDriver() {
        ChampionshipManager manager = getInstance();

        return manager.drivers.stream()
                .max(Comparator.comparingInt(Driver::getPoints))
                .orElse(null);
    }

    public static int getTotalChampionshipPoints() {

        ChampionshipManager manager = getInstance();

        int sum = 0;

        for (Driver d : manager.drivers) {
            sum += d.getPoints();
        }

        return sum;
    }
}