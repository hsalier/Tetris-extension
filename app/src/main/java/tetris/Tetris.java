package tetris;// Tetris.java

import ch.aplu.jgamegrid.*;
import tetris.utility.Logger;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.awt.event.KeyEvent;
import java.awt.*;
import javax.swing.*;

public class Tetris extends JFrame implements GGActListener, TetrisBoard {
    public static final String statisticsFilePath = "statistics.txt";
    private Actor currentBlock = null;  // Currently active block
    private BlockFactory blockFactory;   // block in preview window
    private int score = 0;

    private boolean isAuto = false;

    private int MANUAL_SIMULATION_PERIOD = 300;
    private int MANUAL_DROP_SIMULATION_PERIOD = 50;
    private int AUTO_SIMULATION_PERIOD = 50;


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

        gameGrid1.addActListener(this);
        gameGrid1.setSimulationPeriod(defaultSimulationPeriod());

        // Add the first block to start
        currentBlock = blockFactory.createRandomTetrisBlock();
        gameGrid1.addActor(currentBlock, new Location(6, 0));
        gameGrid1.doRun();

        // Do not lose keyboard focus when clicking this window
        gameGrid2.setFocusable(false);
        setTitle("SWEN30006 Tetris Madness");
        score = 0;
        showScore(score);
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
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(statisticsFilePath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        writer.println("Statistics File");
        writer.flush();
        return logger.getAllLog();
    }


    @Override
    /**
     * highlight for a specific location. Check and use the appropriate color
     * @param location
     * @param highlight
     */
    public void highlightLocations(Location location, boolean highlight) {
        if (highlight) {
            gameGrid1.getBg().fillCell(location, Color.YELLOW);
        } else {
            gameGrid1.setGridColor(new java.awt.Color(255, 3, 0));
        }
    }

    private int defaultSimulationPeriod() {
        return isAuto ? AUTO_SIMULATION_PERIOD : MANUAL_SIMULATION_PERIOD;
    }

    public void moveToNextTetris(Actor t) {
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
        currentBlock = blockFactory.createRandomTetrisBlock();
        gameGrid1.addActor(currentBlock, new Location(6, 0));
        moveToNextTetris(currentBlock);
    }

    /**
     * Handle user input to move block. Arrow left to move left,
     * Arrow right to move right, Arrow up to rotate and
     * Arrow down for going down
      */
    private void moveBlock(int keyEvent) {
        if (currentBlock instanceof I) {
            switch (keyEvent) {
                case KeyEvent.VK_UP:
                    ((I) currentBlock).rotate();
                    break;
                case KeyEvent.VK_LEFT:
                    ((I) currentBlock).left();
                    break;
                case KeyEvent.VK_RIGHT:
                    ((I) currentBlock).right();
                    break;
                case KeyEvent.VK_DOWN:
                    ((I) currentBlock).drop();
                    break;
                default:
                    return;
            }
        } else if (currentBlock instanceof J) {
            switch (keyEvent) {
                case KeyEvent.VK_UP:
                    ((J) currentBlock).rotate();
                    break;
                case KeyEvent.VK_LEFT:
                    ((J) currentBlock).left();
                    break;
                case KeyEvent.VK_RIGHT:
                    ((J) currentBlock).right();
                    break;
                case KeyEvent.VK_DOWN:
                    ((J) currentBlock).drop();
                    break;
                default:
                    return;
            }
        } else if (currentBlock instanceof L) {
            switch (keyEvent) {
                case KeyEvent.VK_UP:
                    ((L) currentBlock).rotate();
                    break;
                case KeyEvent.VK_LEFT:
                    ((L) currentBlock).left();
                    break;
                case KeyEvent.VK_RIGHT:
                    ((L) currentBlock).right();
                    break;
                case KeyEvent.VK_DOWN:
                    ((L) currentBlock).drop();
                    break;
                default:
                    return;
            }
        } else if (currentBlock instanceof O) {
            switch (keyEvent) {
                case KeyEvent.VK_UP:
                    ((O) currentBlock).rotate();
                    break;
                case KeyEvent.VK_LEFT:
                    ((O) currentBlock).left();
                    break;
                case KeyEvent.VK_RIGHT:
                    ((O) currentBlock).right();
                    break;
                case KeyEvent.VK_DOWN:
                    ((O) currentBlock).drop();
                    break;
                default:
                    return;
            }
        } else if (currentBlock instanceof S) {
            switch (keyEvent) {
                case KeyEvent.VK_UP:
                    ((S) currentBlock).rotate();
                    break;
                case KeyEvent.VK_LEFT:
                    ((S) currentBlock).left();
                    break;
                case KeyEvent.VK_RIGHT:
                    ((S) currentBlock).right();
                    break;
                case KeyEvent.VK_DOWN:
                    ((S) currentBlock).drop();
                    break;
                default:
                    return;
            }
        } else if (currentBlock instanceof T) {
            switch (keyEvent) {
                case KeyEvent.VK_UP:
                    ((T) currentBlock).rotate();
                    break;
                case KeyEvent.VK_LEFT:
                    ((T) currentBlock).left();
                    break;
                case KeyEvent.VK_RIGHT:
                    ((T) currentBlock).right();
                    break;
                case KeyEvent.VK_DOWN:
                    ((T) currentBlock).drop();
                    break;
                default:
                    return;
            }
        } else if (currentBlock instanceof Z) {
            switch (keyEvent) {
                case KeyEvent.VK_UP:
                    ((Z) currentBlock).rotate();
                    break;
                case KeyEvent.VK_LEFT:
                    ((Z) currentBlock).left();
                    break;
                case KeyEvent.VK_RIGHT:
                    ((Z) currentBlock).right();
                    break;
                case KeyEvent.VK_DOWN:
                    ((Z) currentBlock).drop();
                    break;
                default:
                    return;
            }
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
                score++;
                showScore(score);
                logger.logEvent("Score: " + score);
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
        gameGrid1.addActor(new Actor("sprites/gameover.gif"), new Location(5, 5));
        gameGrid1.doPause();
        if (isAuto) {
            gameGrid1.doPause();
        }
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

        blockFactory.reset();
        currentBlock = blockFactory.createRandomTetrisBlock();

        gameGrid1.addActor(currentBlock, new Location(6, 0));
        gameGrid1.doRun();
        gameGrid1.requestFocus();
        score = 0;
        showScore(score);
    }

    private int getDelayTime() {
        if (isAuto) {
            return 500;
        } else {
            return 2000;
        }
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
