package tetris;// Tetris.java

import ch.aplu.jgamegrid.*;
import tetris.utility.Logger;

import java.util.*;
import java.awt.event.KeyEvent;
import java.awt.*;
import javax.swing.*;

public class Tetris extends JFrame implements GGActListener, TetrisBoard {
    public static final String STATISTICS_FILE_PATH = "statistics.txt";
    public static final String GAMEOVER_SPRITE_PATH = "sprites/gameover.gif";
    private AbstractPiece currentBlock = null; // Currently active block
    private final BlockFactory blockFactory; // block in preview window
    private final StatsManager statsManager;

    private boolean isAuto = false;
    private SpawnInfo nextSpawnInfo = null;

    private static final int MANUAL_SIMULATION_PERIOD = 300;
    private static final int MANUAL_DROP_SIMULATION_PERIOD = 50;
    private static final int AUTO_SIMULATION_PERIOD = 50;

    Logger logger = new Logger();

    /**
     * Initialise object
      */
    private void initWithProperties(Properties properties) {
        isAuto = Boolean.parseBoolean(properties.getProperty("isAuto"));
    }

    public Tetris(Properties properties) {
        // Initialise value
        initWithProperties(properties);

        // Set up the UI components. No need to modify the UI Components
        tetrisComponents = new TetrisComponents();
        tetrisComponents.initComponents(this);

        blockFactory = new BlockFactory(properties, this, gameGrid2);
        statsManager = new StatsManager();

        gameGrid1.addActListener(this);
        gameGrid1.setSimulationPeriod(defaultSimulationPeriod());

        // Add the first block to start
        SpawnInfo info = blockFactory.createRandomTetrisBlock();
        currentBlock = info.getPiece();
        currentBlock.setFallSpeed(info.getSpeed());
        gameGrid1.addActor(currentBlock, info.getSpawnLoc());
        statsManager.recordPiece(currentBlock.getBlockPiece());
        gameGrid1.doRun();

        // Do not lose keyboard focus when clicking this window
        gameGrid2.setFocusable(false);
        setTitle("SWEN30006 Tetris Madness");
        showScore(statsManager.getScore());
    }

    /**
     * The game is called in a run loop, this method sleeps for 500 milliseconds
     * and only check if the game is over after 500 milliseconds
     */
    public String runApp() {
        setVisible(true);
        while (gameGrid1.isRunning()) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return logger.getAllLog();
    }


    @Override
    /**
     * highlight for a specific location. Check and use the appropriate color
     * @param location
     * @param highlight
     */
    public void highlightLocations(Location location, boolean highlight) {
        if (location == null) {
            return;
        }

        if (highlight) {
            gameGrid1.getBg().fillCell(location, Color.YELLOW);
        } else {
            gameGrid1.setGridColor(new java.awt.Color(255, 3, 0));
        }

        gameGrid1.refresh();
    }

    private int defaultSimulationPeriod() {
        return isAuto ? AUTO_SIMULATION_PERIOD : MANUAL_SIMULATION_PERIOD;
    }

    void moveToNextTetris(AbstractPiece t) {
        currentBlock = t;
        gameGrid1.setSimulationPeriod(defaultSimulationPeriod());
    }

    @Override
    public void speedup() {
        gameGrid1.setSimulationPeriod(MANUAL_DROP_SIMULATION_PERIOD);
    }

    @Override
    /**
     * Check if a specific location is within the game grid
     * @param location
     * @return
     */
    public boolean isInsideBoundary(Location location) {
        if (location.getX() < 0) {
            return false;
        }

        if (location.getX() >= gameGrid1.getNbHorzCells()) {
            return false;
        }
        return true;
    }

    @Override
    public void onBlockLanded() {
        if(nextSpawnInfo != null){
            currentBlock = nextSpawnInfo.getPiece();
            currentBlock.setFallSpeed(nextSpawnInfo.getSpeed());
            gameGrid1.addActor(currentBlock, nextSpawnInfo.getSpawnLoc());
            statsManager.recordPiece(currentBlock.getBlockPiece());
            moveToNextTetris(currentBlock);
        }
    }

    /**
     * Handle user input to move block. Arrow left to move left,
     * Arrow right to move right, Arrow up to rotate and
     * Arrow down for going down
      */
    private void moveBlock(int keyEvent) {
        if (currentBlock == null) return;
        switch (keyEvent) {
            case KeyEvent.VK_UP:    currentBlock.rotate(); break;
            case KeyEvent.VK_LEFT:  currentBlock.left();   break;
            case KeyEvent.VK_RIGHT: currentBlock.right();  break;
            case KeyEvent.VK_DOWN:  currentBlock.drop();   break;
        }
    }

    /**
     * The game is called in a run loop, this method for a tetris is called every
     * 1/30 seconds as the starting point
     */
    public void act() {
        removeFilledLine();
        moveBlock(gameGrid1.getKeyCode());
        logger.logEvent(currentBlock.toString());
    }

    /**
     * Check if a line is completely filled and clear the line and update the score
     */
    private void removeFilledLine() {
        for (int y = 0; y < gameGrid1.nbVertCells; y++) {
            boolean isLineComplete = true;
            TetroBlock[] blocks = new TetroBlock[gameGrid1.nbHorzCells];   // One line
            // Calculate if a line is complete
            for (int x = 0; x < gameGrid1.nbHorzCells; x++) {
                blocks[x] =
                        (TetroBlock) gameGrid1.getOneActorAt(new Location(x, y), TetroBlock.class);
                if (blocks[x] == null) {
                    isLineComplete = false;
                    break;
                }
            }
            if (isLineComplete) {
                // If a line is complete, we remove the component block of the shape that belongs to that line
                for (int x = 0; x < gameGrid1.nbHorzCells; x++)
                    gameGrid1.removeActor(blocks[x]);
                ArrayList<Actor> allBlocks = gameGrid1.getActors(TetroBlock.class);
                for (Actor a : allBlocks) {
                    int z = a.getY();
                    if (z < y)
                        a.setY(z + 1);
                }
                gameGrid1.refresh();
                statsManager.incrementScore();
                showScore(statsManager.getScore());
                logger.logEvent("Score: " + statsManager.getScore());
            }
        }
    }

    /**
     * Show Score
      */
    private void showScore(final int score) {
        scoreText.setText(score + " points");
    }

    @Override
    /**
     * Display the game over
     */
    public void gameOver() {
        gameGrid1.addActor(new Actor(GAMEOVER_SPRITE_PATH), new Location(5, 5));
        gameGrid1.doPause();
        if (isAuto) {
            gameGrid1.doPause();
        }
        statsManager.finaliseRound(STATISTICS_FILE_PATH);
    }

    /**
     * Start a new game
      */
    public void startBtnActionPerformed(java.awt.event.ActionEvent evt) {
        gameGrid1.doPause();
        gameGrid1.removeAllActors();
        gameGrid2.removeAllActors();
        gameGrid1.refresh();
        gameGrid2.refresh();
        gameGrid2.delay(getDelayTime());

        statsManager.nextRound();

        blockFactory.reset();
        SpawnInfo info = blockFactory.createRandomTetrisBlock();
        currentBlock = info.getPiece();
        currentBlock.setFallSpeed(info.getSpeed());

        gameGrid1.addActor(currentBlock, info.getSpawnLoc());
        statsManager.recordPiece(currentBlock.getBlockPiece());
        gameGrid1.doRun();
        gameGrid1.requestFocus();
        showScore(statsManager.getScore());
    }

    private int getDelayTime() {
        if (isAuto) {
            return 500;
        } else {
            return 2000;
        }
    }

    @Override
    public void prepNextBlock(){
        nextSpawnInfo = blockFactory.createRandomTetrisBlock();
    }

    // AUTO GENERATED - do not modify//GEN-BEGIN:variables
    public ch.aplu.jgamegrid.GameGrid gameGrid1;
    public ch.aplu.jgamegrid.GameGrid gameGrid2;
    public javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel2;
    public javax.swing.JPanel jPanel3;
    public javax.swing.JPanel jPanel4;
    public javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JTextArea jTextArea1;
    public javax.swing.JTextField scoreText;
    public javax.swing.JButton startBtn;
    private TetrisComponents tetrisComponents;
    // End of variables declaration//GEN-END:variables
}
