package com.javaquest.model;

public class Player {
    private String name;
    private String job;
    private int level;
    private int hp;
    private int maxHp;

    public Player(String name, String job, int level) {
        this.name = name;
        this.job = job;
        this.level = level;
        this.maxHp = 100 + (level * 10);
        this.hp = this.maxHp;
    }

    // ゲッター
    public String getName() { return name; }
    public String getJob() { return job; }
    public int getLevel() { return level; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }

    // ダメージを受ける
    public void takeDamage(int damage) {
        this.hp = Math.max(0, this.hp - damage);
    }

    // HP割合を計算
    public double getHpPercentage() {
        return (double) hp / maxHp * 100;
    }

    // HPバーを作成
    public String getHpBar(int length) {
        int filled = (int) ((double) hp / maxHp * length);
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < length; i++) {
            bar.append(i < filled ? "■" : "□");
        }
        return bar.toString();
    }
}
