package game.view;

import game.engine.monsters.Dasher;
import game.engine.monsters.Monster;
import game.engine.monsters.MultiTasker;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.List;

public class StatusBadges {

    public static List<Label> buildBadges(Monster m) {
        List<Label> badges = new ArrayList<>();

        if (m.isShielded())
            badges.add(badge("⚔ SHIELD", "#1565C0"));

        if (m.isConfused())
            badges.add(badge("🌀 CONFUSED " + m.getConfusionTurns(), "#E65100"));

        if (m.isFrozen())
            badges.add(badge("❄ FROZEN", "#00838F"));

        if (m instanceof Dasher) {
            Dasher d = (Dasher) m;
            if (d.getMomentumTurns() > 0)
                badges.add(badge("⚡ MOMENTUM " + d.getMomentumTurns(), "#F9A825"));
        }
        if (m instanceof MultiTasker) {
            MultiTasker mt = (MultiTasker) m;
            if (mt.getNormalSpeedTurns() > 0)
                badges.add(badge("🎯 FOCUS " + mt.getNormalSpeedTurns(), "#2E7D32"));
        }
        return badges;
    }

    private static Label badge(String text, String bg) {
        Label l = new Label(text);
        l.setStyle(
            "-fx-background-color:" + bg + ";"
          + "-fx-text-fill:white;"
          + "-fx-padding:2 7;"
          + "-fx-background-radius:5;"
          + "-fx-font-size:10;"
          + "-fx-font-weight:bold;");
        return l;
    }
}
