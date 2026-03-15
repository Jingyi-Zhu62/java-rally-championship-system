public class RallyChampionship {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelCar = new GravelCar("Toyota", "GR Yaris", 380, 30);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20", 390, 40);

        Driver ogier = new Driver("Sebastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tanak", "Estonia", asphaltCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyvaskyla");
        race1.recordResult(ogier, 1, 25);
        race1.recordResult(tanak, 2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville, 4, 12);

        manager.addRaceResult(race1);

        ogier.setCar(asphaltCar);
        rovanpera.setCar(asphaltCar);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville, 2, 18);
        race2.recordResult(ogier, 3, 15);
        race2.recordResult(tanak, 4, 12);

        manager.addRaceResult(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");

        for (Driver d : manager.getDriverStandings()) {
            System.out.println(d.getName() + " (" + d.getCountry() + "): " + d.getPoints() + " points");
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");

        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getPoints() + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + ChampionshipManager.totalDrivers);
        System.out.println("Total Races: " + ChampionshipManager.totalRaces);

        System.out.println("Average Points Per Driver: " +
                ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDriverStandings()));

        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.findMostSuccessfulCountry(manager.getDriverStandings()));

        System.out.println("Total Championship Points: " +
                ChampionshipManager.getTotalChampionshipPoints());

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");

        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}