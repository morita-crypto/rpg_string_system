# RPG String System - Java String学習教材

## 📚 概要
このプロジェクトは、高校生向けのJava String操作学習教材です。RPG（ロールプレイングゲーム）の要素を使って、楽しみながらString.format()やStringBuilderなどの文字列操作を学べます。

## 🎯 学習目標
- String.format()の基本的な使い方
- 文字列の整形とフォーマット
- StringBuilderを使った効率的な文字列構築
- 実際のアプリケーションでの文字列操作

## 📁 プロジェクト構造

```
rpg_string_system/
├── src/
│   ├── com/javaquest/
│   │   ├── RPGSystem.java          # メインクラス（デモ実行）
│   │   ├── model/
│   │   │   └── Player.java         # プレイヤーモデル
│   │   └── logger/
│   │       └── BattleLogger.java   # バトルログシステム
│   └── practice/
│       ├── ItemFormatter.java      # アイテム表示練習
│       └── SkillDescriptionGenerator.java # スキル説明生成
├── bin/                            # コンパイル済みクラス
└── README.md                       # このファイル
```

## 🚀 実行方法

### 1. 基本デモの実行
```bash
# メインクラスを実行
java -cp bin com.javaquest.RPGSystem
```

### 2. 練習問題の実行
```bash
# アイテムフォーマット練習
java -cp bin practice.ItemFormatter

# スキル説明生成練習
java -cp bin practice.SkillDescriptionGenerator
```

## 📖 学習内容

### 1. String.format()の基本
```java
// 基本的な使い方
String name = "勇者";
int level = 15;
System.out.println(String.format("[%s] Lv.%d", name, level));
// 出力: [勇者] Lv.15

// 桁揃え（右寄せ）
System.out.println(String.format("HP:%3d/%3d", 80, 150));
// 出力: HP: 80/150

// 桁揃え（左寄せ）
System.out.println(String.format("%-10s: %d", "攻撃力", 50));
// 出力: 攻撃力    : 50
```

### 2. プレイヤー情報の整形
```java
// 詳細表示の例
String formatPlayerDetailed(Player p) {
    return String.format("[%s] Lv.%2d HP:%3d/%3d (%.0f%%)",
        p.getName(),
        p.getLevel(),
        p.getHp(),
        p.getMaxHp(),
        p.getHpPercentage()
    );
}
```

### 3. StringBuilderを使った動的文字列構築
```java
private static String generateDescription(Skill skill) {
    StringBuilder sb = new StringBuilder();
    sb.append("【").append(skill.name).append("】\n");
    sb.append(String.format("  消費MP: %d\n", skill.mpCost));
    sb.append("  効果: ").append(skill.effect);
    return sb.toString();
}
```

## 🎮 実行例

### メインデモ実行結果
```
=== String.format() デモ ===

[勇者] Lv.15
HP: 80/150
攻撃力    : 50
勝率: 85.7%

=== プレイヤー情報フォーマット ===

【シンプル表示】
[アリス] Lv.15

【詳細表示】
[アリス] Lv.15 HP:230/250 (92%)
[ボブ] Lv.12 HP:220/220 (100%)

=== バトルログシステム ===

【ターン 1】
  スライム の攻撃！ アリス に 20 ダメージ！
【ターン 2】
  アリス の攻撃！ スライム に 35 ダメージ！
【ターン 3】
  アリス は 剣技・疾風斬 を使った！ スライム に 60 ダメージ！
─────────────────────
勝利！
  経験値 +120
  ゴールド +80
```

## 🔧 トラブルシューティング

### よくある問題と解決方法

#### 1. コンパイルエラー
**問題**: `javac`コマンドでコンパイルできない
```bash
# 解決方法: クラスパスを指定してコンパイル
javac -d bin src/com/javaquest/*.java src/com/javaquest/model/*.java src/com/javaquest/logger/*.java
javac -d bin src/practice/*.java
```

#### 2. 実行時エラー
**問題**: `ClassNotFoundException`が発生
```bash
# 解決方法: 正しいクラスパスで実行
java -cp bin com.javaquest.RPGSystem
```

#### 3. 文字化け
**問題**: 日本語が正しく表示されない
```bash
# 解決方法: エンコーディングを指定
javac -encoding UTF-8 -d bin src/com/javaquest/*.java
java -Dfile.encoding=UTF-8 -cp bin com.javaquest.RPGSystem
```

#### 4. フォーマットが崩れる
**問題**: 表示が揃わない
- **原因**: 全角文字と半角文字の幅の違い
- **解決**: 日本語文字列の長さを考慮した調整が必要

## 📝 補足説明

### String.format()のフォーマット指定子
| 指定子 | 説明 | 例 |
|--------|------|-----|
| `%s` | 文字列 | `String.format("%s", "勇者")` |
| `%d` | 整数 | `String.format("%d", 100)` |
| `%f` | 浮動小数点 | `String.format("%.1f", 85.7)` |
| `%3d` | 3桁右寄せ | `String.format("%3d", 50)` → " 50" |
| `%-10s` | 10文字左寄せ | `String.format("%-10s", "攻撃")` → "攻撃      " |
| `%03d` | 3桁ゼロ埋め | `String.format("%03d", 5)` → "005" |

### StringBuilderのメリット
- **効率性**: 大量の文字列連結で高速
- **メモリ効率**: 不要なオブジェクト生成を避ける
- **可読性**: 複雑な文字列構築が分かりやすい

### 実践的な使用場面
1. **ゲーム画面の表示**: プレイヤー情報、ステータス表示
2. **ログ出力**: バトル結果、システムメッセージ
3. **データ整形**: CSV出力、レポート生成
4. **ユーザーインターフェース**: メニュー表示、選択肢

## 🎯 練習課題

### 初級
1. 新しいアイテムを`ItemFormatter.java`に追加してみよう
2. プレイヤーのレベルアップメッセージを作成してみよう

### 中級
3. 経験値バーを表示する機能を追加してみよう
4. 複数の敵との戦闘ログを作成してみよう

### 上級
5. セーブデータの文字列フォーマットを設計してみよう
6. 装備品の詳細表示システムを作成してみよう

## 🔗 参考資料
- [Oracle Java Documentation - String](https://docs.oracle.com/javase/8/docs/api/java/lang/String.html)
- [Oracle Java Documentation - StringBuilder](https://docs.oracle.com/javase/8/docs/api/java/lang/StringBuilder.html)
- [Java String.format() チートシート](https://www.baeldung.com/java-string-formatter)

---
**作成者**: Java学習教材プロジェクト  
**対象**: 高校生・プログラミング初学者  
**更新日**: 2026年