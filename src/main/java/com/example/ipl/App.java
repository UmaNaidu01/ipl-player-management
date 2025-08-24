package com.example.ipl;

import com.example.ipl.controller.PlayerController;
import com.example.ipl.model.Player;
import com.example.ipl.view.PlayerView;

public class App {
    public static void main(String[] args) {
        PlayerView view = new PlayerView();
        PlayerController controller = new PlayerController(view);

        // Add some players
        controller.addPlayer(new Player(1, "Virat Kohli", "RCB", "Batsman", 7000, 4));
        controller.addPlayer(new Player(2, "MS Dhoni", "CSK", "Wicketkeeper", 5000, 0));
        controller.addPlayer(new Player(3, "Jasprit Bumrah", "MI", "Bowler", 500, 150));

        // Show details
        controller.showTeam("RCB");
        controller.showTopScorer();
        controller.showTopWicketTaker();

        controller.updateRuns(1, 50);
        controller.updateWickets(3, 2);
        controller.showPlayer(1);
        controller.showPlayer(3);
    }
}
