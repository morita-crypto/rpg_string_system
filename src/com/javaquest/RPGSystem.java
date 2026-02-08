package com.javaquest;

import com.javaquest.logger.BattleLogger;
import com.javaquest.model.Player;

public class RPGSystem {
    public static void main(String[] args) {

        // Demo 1: String.format() の基本
        demoStringFormat();

        // Demo 2: プレイヤー情報の整形
        demoPlayerFormat();

        // Demo 3: バトルログシステム
        demoBattleLog();

    }

    /**
     * Demo 1: String.format() の基本
     */
    private static void demoStringFormat() {
        System.out.println("=== String.format() デモ ===\n");

        // 基本的な使い方
        String name = "勇者";
        int level = 15;
        System.out.println(String.format("[%s] Lv.%d", name, level));

        // 桁揃え（右寄せ）
        System.out.println(String.format("HP:%3d/%3d", 80, 150));

        // 桁揃え（左寄せ）
        System.out.println(String.format("%-10s: %d", "攻撃力", 50));

        // 小数点制御
        System.out.println(String.format("勝率: %.1f%%", 85.7));

        System.out.println();
    }

    /**
     * Demo 2: プレイヤー情報の整形
     */
    private static void demoPlayerFormat() {
        System.out.println("=== プレイヤー情報フォーマット ===\n");

        Player hero = new Player("アリス", "勇者", 15);
        Player mage = new Player("ボブ", "魔法使い", 12);

        // シンプル表示
        System.out.println("【シンプル表示】");
        System.out.println(formatPlayerSimple(hero));
        System.out.println();

        // 詳細表示
        System.out.println("【詳細表示】");
        System.out.println(formatPlayerDetailed(hero));
        System.out.println(formatPlayerDetailed(mage));
        System.out.println();

    }

    /**
     * Demo 3: バトルログシステム
     */
    private static void demoBattleLog() {
        System.out.println("=== バトルログシステム ===\n");

        Player hero = new Player("アリス", "勇者", 15);
        BattleLogger logger = new BattleLogger();

        // バトルシミュレーション
        logger.startTurn();
        hero.takeDamage(20);
        logger.logAttack("スライム", hero.getName(), 20);

        logger.startTurn();
        logger.logAttack(hero.getName(), "スライム", 35);

        logger.startTurn();
        logger.logSkill(hero.getName(), "剣技・疾風斬", "スライム", 60);

        logger.logVictory(120, 80);
        logger.printAll();
    }

    // === ヘルパーメソッド ===

    /**
     * シンプルなプレイヤー表示
     */
    private static String formatPlayerSimple(Player p) {
        return String.format("[%s] Lv.%d", p.getName(), p.getLevel());
    }

    /**
     * 詳細なプレイヤー表示
     */
    private static String formatPlayerDetailed(Player p) {
        return String.format("[%s] Lv.%2d HP:%3d/%3d (%.0f%%)",
            p.getName(),
            p.getLevel(),
            p.getHp(),
            p.getMaxHp(),
            p.getHpPercentage()
        );
    }

}
