package io;

import java.util.HashMap;
import java.util.Map;

public class Messages {
    private static String currentLang = "MN"; // Default нь Монгол
    private static final Map<String, Map<String, String>> langMap = new HashMap<>();

    static {
        // Монгол хэл
        Map<String, String> mn = new HashMap<>();
        mn.put("welcome", "⚔️ ТУЛААНД ТАВТАЙ МОРИЛ! ⚔️");
        mn.put("your_turn", "--- ТАНЫ ЭЭЛЖ ---");
        mn.put("enemy_turn", "--- ДАЙСНЫ ЭЭЛЖ ---");
        mn.put("no_mana", "⚠️ Мана хүрэлцэхгүй байна!");
        mn.put("win", "🏆 БАЯР ХҮРГЭЕ! ТА ЯЛЛАА.");
        mn.put("lose", "💀 ТА ЯЛАГДЛАА. ДАХИН ОРОЛДОНО УУ.");
        mn.put("hand", "ТАНЫ ГАРТ БАЙГАА КАРТУУД:");

        // Англи хэл
        Map<String, String> en = new HashMap<>();
        en.put("welcome", "⚔️ WELCOME TO THE BATTLE! ⚔️");
        en.put("your_turn", "--- YOUR TURN ---");
        en.put("enemy_turn", "--- ENEMY TURN ---");
        en.put("no_mana", "⚠️ Not enough Mana!");
        en.put("win", "🏆 CONGRATULATIONS! YOU WIN.");
        en.put("lose", "💀 YOU LOST. TRY AGAIN.");
        en.put("hand", "YOUR CURRENT HAND:");

        langMap.put("MN", mn);
        langMap.put("EN", en);
    }

    public static void setLanguage(String lang) {
        currentLang = lang;
    }

    public static String get(String key) {
        return langMap.get(currentLang).get(key);
    }
}
