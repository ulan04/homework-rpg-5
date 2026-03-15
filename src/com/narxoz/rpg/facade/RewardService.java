package com.narxoz.rpg.facade;

public class RewardService {
    public String determineReward(AdventureResult battleResult) {
        if (battleResult == null) {
            return "No adventure";
        }
        String winner = battleResult.getWinner();
        if (winner == null || winner.isBlank()) {
            return "No winner, no reward";
        }
        if ("Double KO".equals(winner)) {
            return "Both sides fell; relic lost in the ruins";
        }
        if ("Invalid setup".equals(winner)) {
            return "Adventure could not start";
        }

        int efficiencyBonus = Math.max(1, 12 - battleResult.getRounds());
        if (winner.toLowerCase().contains("boss")) {
            return "Retreat with no spoils";
        }
        return "Treasure chest + " + (efficiencyBonus * 10) + " gold";
    }
}
