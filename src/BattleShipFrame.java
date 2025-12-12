import javax.swing.*;
import java.awt.*;

public class BattleShipFrame extends JFrame {
    private JButton[][] buttonBoard = new JButton[10][10];
    Ref ref = new Ref();

    JLabel qMissLabel = new JLabel();
    JLabel qStrikeLabel = new JLabel();
    JLabel tHitLabel = new JLabel();
    JLabel tMissLabel = new JLabel();

    public BattleShipFrame() {
        setTitle("Battle Ship");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ref.placeShips();
        setLayout(new BorderLayout());

        createTitlePanel();
        createBoardPanel();
        createOverviewPanel();

        setVisible(true);
    }

    private void createTitlePanel() {
        JPanel titlePanel = new JPanel();
        JLabel titleLabel = new JLabel("Battle Ship");
        titleLabel.setFont(new Font(titleLabel.getFont().getFontName(), Font.BOLD, 16));
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);
    }

    private void createBoardPanel() {
        JPanel boardPanel = new JPanel(new GridLayout(10, 10));
        for (int r =  0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                JButton button = new JButton("[ ]");
                int row = r;
                int col = c;
                button.addActionListener(e -> inputHit(row, col, button));
                buttonBoard[r][c] = button;
                boardPanel.add(button);
            }
        }
        add(boardPanel, BorderLayout.CENTER);
    }

    private void inputHit(int row, int col, JButton button) {
        int result = ref.tryHit(row, col);
        boolean allSunk = true;
        if (result == 1) {
            button.setText("X");
            button.setEnabled(false);

            for (Ship s : ref.getShips()) {
                if (!s.shipSunk()) {
                    allSunk = false;
                    break;
                }
            }
            if (allSunk) {
                int choice = JOptionPane.showConfirmDialog(BattleShipFrame.this, "You won!\n Play again?");
                if (choice == JOptionPane.YES_OPTION) {
                    resetGame();
                } else if (choice == JOptionPane.CANCEL_OPTION) {
                    return;
                } else if (choice == JOptionPane.NO_OPTION) {
                    return;
                }
            }
        } else if (result == 2) {
            button.setText(".");
            button.setEnabled(false);
            if (ref.qStrike == 3) {
                loseReplay();
            }
        } else if (result == 3) {
            JOptionPane.showMessageDialog(BattleShipFrame.this, "Ship sunk!");
            button.setText("X");
            button.setEnabled(false);

            for (Ship s : ref.getShips()) {
                if (!s.shipSunk()) {
                    allSunk = false;
                    break;
                }
            }
            if (allSunk) {
                int choice = JOptionPane.showConfirmDialog(BattleShipFrame.this, "You won!\n Play again?");
                if (choice == JOptionPane.YES_OPTION) {
                    resetGame();
                } else if (choice == JOptionPane.CANCEL_OPTION) {
                    return;
                } else if (choice == JOptionPane.NO_OPTION) {
                    System.exit(0);
                }
            }
        }
        updateStats();
    }

    private void createOverviewPanel() {
        JPanel overviewPanel = new JPanel(new BorderLayout());
        JPanel statsPanel = new JPanel(new GridLayout(2,2));

        qMissLabel = new JLabel("Miss Combo [0-5]: 0");
        qStrikeLabel  = new JLabel("Strikes [0-3]: 0");
        tHitLabel = new JLabel("Total Hits [0-17]: 0");
        tMissLabel = new JLabel("Total Misses [0-83]: 0");
        statsPanel.add(qMissLabel);
        statsPanel.add(tHitLabel);
        statsPanel.add(qStrikeLabel);
        statsPanel.add(tMissLabel);

        JPanel controlPanel = new JPanel();
        JButton replayBtn = new JButton("Replay");
        JButton quitBtn = new  JButton("Quit");

        replayBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(BattleShipFrame.this, "Are you sure you want to replay?");
            if (choice == JOptionPane.YES_OPTION) {
                resetGame();
            } else if (choice == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (choice == JOptionPane.NO_OPTION) {
                return;
            }
        });

        quitBtn.addActionListener(e-> {
            int choice = JOptionPane.showConfirmDialog(BattleShipFrame.this, "Are you sure you want to quit?");
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        controlPanel.add(replayBtn);
        controlPanel.add(quitBtn);

        overviewPanel.add(statsPanel, BorderLayout.CENTER);
        overviewPanel.add(controlPanel, BorderLayout.SOUTH);

        add(overviewPanel, BorderLayout.SOUTH);
    }

    private void updateStats() {
        qMissLabel.setText("Miss Combo [0-5]: " + ref.qMiss);
        qStrikeLabel.setText("Strikes [0-3]: " + ref.qStrike);
        tMissLabel.setText("Total Misses [0-83]: " + ref.tMiss);
        tHitLabel.setText("Total Hits [0-17]: " + ref.tHit);
    }

    private void resetGame() {
        ref = new Ref();
        ref.placeShips();

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                JButton button = buttonBoard[i][j];
                button.setText("[ ]");
                button.setEnabled(true);
            }
        }

        ref.qMiss = 0;
        ref.qStrike = 0;
        ref.tMiss = 0;
        ref.tHit = 0;
        updateStats();
    }

    private void loseReplay() {
        int choice = JOptionPane.showConfirmDialog(this, "Three Strikes! You've lost. \nPlay again?");
        if (choice == JOptionPane.YES_OPTION) {
            resetGame();
        } else if (choice == JOptionPane.CANCEL_OPTION) {
            return;
        } else if (choice == JOptionPane.NO_OPTION) {
            System.exit(0);
        }
    }
}
