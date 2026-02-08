package practice;

import java.util.HashMap;
import java.util.Map;

public class SkillDescriptionGenerator {
	static class Skill {
        String name;
        int mpCost;
        double damageMultiplier;
        String effect;
        
        Skill(String name, int mpCost, double damageMultiplier, String effect) {
            this.name = name;
            this.mpCost = mpCost;
            this.damageMultiplier = damageMultiplier;
            this.effect = effect;
        }
    }
    
    public static void main(String[] args) {
        Map<String, Skill> skills = new HashMap<>();
        skills.put("ファイア", new Skill("ファイア", 15, 1.5, "炎属性ダメージ"));
        skills.put("ヒール", new Skill("ヒール", 10, 0.0, "HP50回復"));
        skills.put("サンダー", new Skill("サンダー", 20, 2.0, "雷属性ダメージ、麻痺効果"));
        
        for (Skill skill : skills.values()) {
            System.out.println(generateDescription(skill));
            System.out.println();
        }
    }
    
    private static String generateDescription(Skill skill) {
        StringBuilder sb = new StringBuilder();
        sb.append("【").append(skill.name).append("】\n");
        sb.append(String.format("  消費MP: %d\n", skill.mpCost));
        
        if (skill.damageMultiplier > 0) {
            sb.append(String.format("  ダメージ: %.1f倍\n", skill.damageMultiplier));
        }
        
        sb.append("  効果: ").append(skill.effect);
        
        return sb.toString();
    }
}
