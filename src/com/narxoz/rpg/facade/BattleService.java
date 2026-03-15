package com.narxoz.rpg.facade;

import com.narxoz.rpg.decorator.AttackAction;
import com.narxoz.rpg.enemy.BossEnemy;
import com.narxoz.rpg.hero.HeroProfile;

import java.util.Random;

public class BattleService {
    private Random random = new Random(1L);

    public BattleService setRandomSeed(long seed) {
        this.random = new Random(seed);
        return this;
    }

    public AdventureResult battle(HeroProfile hero, BossEnemy boss, AttackAction action, String preparationNote) {
        AdventureResult result = new AdventureResult();
        if (preparationNote != null && !preparationNote.isBlank()) {
            result.addLine(preparationNote);
        }

        if (hero == null || boss == null || action == null) {
            result.setWinner("Invalid setup");
            result.setRounds(0);
            result.addLine("Battle aborted: missing participants or action.");
            return result;
        }

        final int maxRounds = 10;
        int rounds = 0;

        while (hero.isAlive() && boss.isAlive() && rounds < maxRounds) {
            rounds++;
            result.addLine("Round " + rounds + ":");

            int heroDamage = Math.max(0, action.getDamage());
            boss.takeDamage(heroDamage);
            result.addLine("  Hero uses " + action.getActionName() + " for " + heroDamage
                    + " damage (" + action.getEffectSummary() + ")");
            if (!boss.isAlive()) {
                result.addLine("  Boss is defeated.");
                break;
            }

            int variance = random.nextInt(5) - 2; // -2..2 variance for slight unpredictability
            int bossDamage = Math.max(0, boss.getAttackPower() + variance);
            hero.takeDamage(bossDamage);
            result.addLine("  Boss strikes back for " + bossDamage + " damage.");
            if (!hero.isAlive()) {
                result.addLine("  Hero falls.");
            }
        }

        result.setRounds(rounds);
        result.addLine("Final HP -> Hero: " + hero.getHealth() + ", Boss: " + boss.getHealth());

        if (hero.isAlive() && !boss.isAlive()) {
            result.setWinner(hero.getName());
        } else if (!hero.isAlive() && boss.isAlive()) {
            result.setWinner(boss.getName());
        } else if (!hero.isAlive() && !boss.isAlive()) {
            result.setWinner("Double KO");
        } else {
            // Fallback winner when max rounds reached
            result.setWinner(hero.getHealth() >= boss.getHealth() ? hero.getName() : boss.getName());
        }

        return result;
    }
}
