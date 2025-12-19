package OOPS_Conceept.agregation;
import java.util.*;

class Player {
    private String name;

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Team {
    private List<Player> players;  // Aggregation

    public Team() {
        players = new ArrayList<>();
    }

    public void addPlayer(Player player) {
        players.add(player);
    }
    // public void showDetails(){
    //     System.out.println();
    // }
    
}

public class first {
    public static void main(String[] args) {
        Player player1 = new Player("Alice");
        Player player2 = new Player("Bob");
        Team team = new Team();
        team.addPlayer(player1);
        team.addPlayer(player2);  // Players exist independently of the team.
        // team.showDetails();
    }
}

