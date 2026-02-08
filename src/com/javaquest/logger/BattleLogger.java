package com.javaquest.logger;

import java.util.ArrayList;
import java.util.List;

/**
 * バトルログを管理するクラス
 * RPGゲームでの戦闘の流れを記録し、整形して表示する機能を提供します。
 * 
 * @author Java学習教材プロジェクト
 * @version 1.0
 */
public class BattleLogger {
    private List<String> logs;
    private int turnCount;

    /**
     * BattleLoggerのコンストラクタ
     * ログリストとターンカウンターを初期化します。
     */
    public BattleLogger() {
        this.logs = new ArrayList<>();
        this.turnCount = 0;
    }

    /**
     * 新しいターンを開始します
     * ターンカウンターを増加させ、ターン開始のログを追加します。
     */
    public void startTurn() {
        turnCount++;
        logs.add(String.format("【ターン %d】", turnCount));
    }

    /**
     * 攻撃ログを追加します
     * 攻撃者、対象、ダメージ量を整形してログに記録します。
     * 
     * @param attacker 攻撃者の名前
     * @param target 攻撃対象の名前
     * @param damage 与えたダメージ量
     */
    public void logAttack(String attacker, String target, int damage) {
        String log = String.format("  %s の攻撃！ %s に %d ダメージ！", 
            attacker, target, damage);
        logs.add(log);
    }

    /**
     * スキル使用ログを追加します
     * スキル使用者、スキル名、対象、ダメージ量を整形してログに記録します。
     * 
     * @param user スキル使用者の名前
     * @param skillName 使用したスキルの名前
     * @param target スキル対象の名前
     * @param damage 与えたダメージ量
     */
    public void logSkill(String user, String skillName, String target, int damage) {
        String log = String.format("  %s は %s を使った！ %s に %d ダメージ！", 
            user, skillName, target, damage);
        logs.add(log);
    }

    /**
     * 勝利ログを追加します
     * 戦闘勝利時の区切り線、勝利メッセージ、獲得経験値、獲得ゴールドをログに記録します。
     * 
     * @param exp 獲得した経験値
     * @param gold 獲得したゴールド
     */
    public void logVictory(int exp, int gold) {
        logs.add("─────────────────────");
        logs.add("勝利！");
        logs.add(String.format("  経験値 +%d", exp));
        logs.add(String.format("  ゴールド +%d", gold));
    }

    /**
     * 記録されたすべてのログを標準出力に表示します
     * ヘッダーとフッターを含む整形された形式で出力されます。
     */
    public void printAll() {
        System.out.println("\n=== バトルログ ===");
        for (String log : logs) {
            System.out.println(log);
        }
        System.out.println("==================\n");
    }
}
