public class Tournament {
    private Team teams[];

    Tournament(Team[] teams)
    {
        this.teams = teams;
    }

    Tournament(Tournament other)
    {
        this.teams=new Team[other.teams.length];
        for (int i = 0; i <other.teams.length ; i++) {
            this.teams[i]=new Team(other.teams[i].getName(), other.teams[i].getScore());
        }
    }
    void join(Tournament other){
        Team[] combined = new Team[this.teams.length + other.teams.length];
        for (int i = 0; i < this.teams.length; i++)
        {
            combined[i] = this.teams[i];
        }
        for (int j = 0; j < other.teams.length; j++)
        {
            combined[this.teams.length + j] = other.teams[j];
        }
        this.teams = combined;
    }

    void printTeams()
    {
        for (Team team : teams)
        {
            System.out.println(team.getName() + " - " + team.getScore());
        }
    }

}
