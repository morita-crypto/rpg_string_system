package practice;

/**
 * アイテム情報を整形して表示するクラス
 * String.format()を使用したアイテム一覧の表示練習用クラスです。
 */
public class ItemFormatter {
	/**
	 * メインメソッド
	 * サンプルアイテムを表示してString.format()の使用例を示します。
	 * 
	 * @param args コマンドライン引数（使用しません）
	 */
	public static void main(String[] args) {
        System.out.println("=== アイテム一覧 ===");
        
        formatItem(1, "ポーション", 50, "HP+50");
        formatItem(2, "エリクサー", 500, "HP+MAX");
        formatItem(3, "魔法の杖", 1200, "魔力+10");        
    }
    
    /**
     * アイテム情報を整形して表示します
     * ID、名前、価格、効果を指定されたフォーマットで1行に表示します。
     * 
     * @param id アイテムID（3桁ゼロ埋めで表示）
     * @param name アイテム名（15文字左寄せで表示）
     * @param price アイテムの価格（5桁右寄せで表示）
     * @param effect アイテムの効果説明
     */
    private static void formatItem(int id, String name, int price, String effect) {
        System.out.println(String.format(
            "[%03d] %-15s 価格: %5dG 効果: %s",
            id, name, price, effect
        ));
    }
}
