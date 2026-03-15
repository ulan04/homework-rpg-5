package com.narxoz.rpg;

import com.narxoz.rpg.decorator.AttackAction;
import com.narxoz.rpg.decorator.BasicAttack;
import com.narxoz.rpg.decorator.CriticalFocusDecorator;
import com.narxoz.rpg.decorator.FireRuneDecorator;
import com.narxoz.rpg.decorator.PoisonCoatingDecorator;
import com.narxoz.rpg.enemy.BossEnemy;
import com.narxoz.rpg.facade.AdventureResult;
import com.narxoz.rpg.facade.DungeonFacade;
import com.narxoz.rpg.hero.HeroProfile;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Homework 5 Demo: Decorator + Facade ===\n");

        AttackAction basic = new BasicAttack("Blade Slash", 12);
        AttackAction fireBlade = new FireRuneDecorator(basic);
        AttackAction poisonBlade = new PoisonCoatingDecorator(basic);
        AttackAction criticalFlame = new CriticalFocusDecorator(new FireRuneDecorator(new PoisonCoatingDecorator(basic)));

        System.out.println("--- Decorator Preview ---");
        printAction("Base", basic);
        printAction("Fire only", fireBlade);
        printAction("Poison only", poisonBlade);
        printAction("Critical + Fire + Poison", criticalFlame);

        System.out.println("\n--- Facade Preview ---");
        HeroProfile hero = new HeroProfile("Aria of Dawn", 90);
        BossEnemy boss = new BossEnemy("Obsidian Warden", 130, 18);
        DungeonFacade facade = new DungeonFacade().setRandomSeed(42L);
        AdventureResult result = facade.runAdventure(hero, boss, criticalFlame);

        System.out.println("Winner: " + result.getWinner());
        System.out.println("Rounds: " + result.getRounds());
        System.out.println("Reward: " + result.getReward());
        for (String line : result.getLog()) {
            System.out.println(line);
        }

        System.out.println("\n=== Demo Complete ===");
    }

    private static void printAction(String label, AttackAction action) {
        System.out.println(label + " -> " + action.getActionName());
        System.out.println("   Damage: " + action.getDamage());
        System.out.println("   Effects: " + action.getEffectSummary());
    }
}
