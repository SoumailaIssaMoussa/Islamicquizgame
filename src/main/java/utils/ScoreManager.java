package utils;

import java.util.prefs.Preferences;

public class ScoreManager {
    private static final Preferences prefs = Preferences.userNodeForPackage(ScoreManager.class);

    public static void saveHighScore(String category, int score) {
        int currentHigh = prefs.getInt(category + "_highscore", 0);
        if (score > currentHigh) {
            prefs.putInt(category + "_highscore", score);
        }
    }

    public static int getHighScore(String category) {
        return prefs.getInt(category + "_highscore", 0);
    }
}
