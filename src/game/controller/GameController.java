package game.controller;

import game.engine.Game;
import game.engine.Role;
import game.engine.monsters.Monster;
import game.engine.exceptions.InvalidMoveException;
import game.engine.exceptions.OutOfEnergyException;
import game.view.*;
import javafx.scene.control.Alert;

import java.io.IOException;

public class GameController {

    private Game            game;
    private BoardView       boardView;
    private MonsterCardView playerCard;
    private MonsterCardView opponentCard;
    private ActionPanelView actionPanel;
    private EventLogView    eventLog;
    private CardPopup       cardPopup;
    private WinScreenView   winScreen;

    public GameController() {}

    public void setViews(BoardView boardView,
                         MonsterCardView playerCard,
                         MonsterCardView opponentCard,
                         ActionPanelView actionPanel,
                         EventLogView eventLog,
                         CardPopup cardPopup,
                         WinScreenView winScreen) {
        this.boardView    = boardView;
        this.playerCard   = playerCard;
        this.opponentCard = opponentCard;
        this.actionPanel  = actionPanel;
        this.eventLog     = eventLog;
        this.cardPopup    = cardPopup;
        this.winScreen    = winScreen;
    }

    public void startGame(Role playerRole) throws IOException {
        game = new Game(playerRole);
        boardView.buildBoard(game.getBoard());
        refreshAll();
        eventLog.appendEvent("🚪 The Floor is open! Good luck, " 
            + game.getPlayer().getName() + "!", "#CE93D8");
        
    }

    public void onRollDice() {
        try {
            if (game.getCurrent().isFrozen()) {
                actionPanel.showFreezeNotice(game.getCurrent().getName());
            }

            int prevPlayerPos = game.getPlayer().getPosition();
            int prevOppPos    = game.getOpponent().getPosition();

            game.playTurn();

            int newPlayerPos = game.getPlayer().getPosition();
            int newOppPos    = game.getOpponent().getPosition();

            actionPanel.animateDice(game.getLastRoll());

            boardView.setPlayerPositions(prevPlayerPos, newPlayerPos);
            boardView.setOpponentPositions(prevOppPos, newOppPos);

            refreshAll();
            logMovement(prevPlayerPos, newPlayerPos, prevOppPos, newOppPos);
            checkWinner();
        } catch (InvalidMoveException e) {
            showAlert("Invalid Move", e.getMessage());
        }
    }

    public void onUsePowerup() {
        try {
            game.usePowerup();
            refreshAll();
            eventLog.appendEvent("⚡ " + game.getCurrent().getName()
                + " used their powerup!", "#FFD700");
        } catch (OutOfEnergyException e) {
            showAlert("Not Enough Energy", e.getMessage());
        }
    }

    // ─── Private helpers ─────────────────────────────────────────────────────

    private void refreshAll() {
        boardView.update(game.getBoard());
        playerCard.update(game.getPlayer());
        opponentCard.update(game.getOpponent());
        actionPanel.update(game.getCurrent());
    }

    private void logMovement(int prevP, int newP, int prevO, int newO) {
        if (prevP != newP)
            eventLog.logMove(game.getPlayer().getName(), prevP, newP);
        if (prevO != newO)
            eventLog.logMove(game.getOpponent().getName(), prevO, newO);
    }

    public void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void checkWinner() {
        Monster winner = game.getWinner();
        if (winner != null) {
            actionPanel.disableAll();
            winScreen.show(winner, game.getPlayer(), game.getOpponent());
            eventLog.appendEvent("🏆 " + winner.getName() + " WINS!", "#FFD700");
        }
    }
}
