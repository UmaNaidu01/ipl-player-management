package com.example.ipl.controller;

import com.example.ipl.model.Player;
import com.example.ipl.view.PlayerView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.view = view;
    }

    public void addPlayer(Player player) {
        players.add(player);
        view.displayMessage("Player added: " + player.getName());
    }

    public void updateRuns(int id, int runs) {
        players.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresent(p -> {
                    p.setRuns(p.getRuns() + runs);
                    view.displayMessage("Updated runs for " + p.getName());
                });
    }

    public void updateWickets(int id, int wickets) {
        players.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresent(p -> {
                    p.setWickets(p.getWickets() + wickets);
                    view.displayMessage("Updated wickets for " + p.getName());
                });
    }

    public void showTeam(String team) {
        List<Player> teamPlayers = players.stream()
                .filter(p -> p.getTeam().equalsIgnoreCase(team))
                .collect(Collectors.toList());
        view.displayPlayers(teamPlayers);
    }

    public void showPlayer(int id) {
        players.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresentOrElse(view::displayPlayer,
                        () -> view.displayMessage("Player not found"));
    }

    public void showTopScorer() {
        players.stream()
                .max(Comparator.comparing(Player::getRuns))
                .ifPresent(p -> view.displayMessage("Top Scorer: " + p.getName() + " (" + p.getRuns() + " runs)"));
    }

    public void showTopWicketTaker() {
        players.stream()
                .max(Comparator.comparing(Player::getWickets))
                .ifPresent(p -> view.displayMessage("Top Wicket Taker: " + p.getName() + " (" + p.getWickets() + " wickets)"));
    }
}
