public class Main {
    public static void main(String[] args) {
        Team[] groupA = {
                new Team("Lions", 3),
                new Team("Tigers", 5)
        };
        Team[] groupB = {
                new Team("Bears", 2),
                new Team("Wolves", 4)
        };

        Tournament tournamentA = new Tournament(groupA);
        Tournament tournamentB = new Tournament(groupB);

        System.out.println("Tournament A:");
        tournamentA.printTeams();

        System.out.println("Tournament B:");
        tournamentB.printTeams();

        tournamentA.join(tournamentB);

        System.out.println("Tournament A after joining with B:");
        tournamentA.printTeams();
    }
}
