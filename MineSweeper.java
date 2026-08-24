import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class MineSweeper extends JFrame {
    private static final int ROWS = 10;
    private static final int COLS = 10;
    private static final int TOTAL_MINES = 10;

    private boolean[][] mines = new boolean[ROWS][COLS];
    private boolean[][] revealed = new boolean[ROWS][COLS];
    private boolean[][] flagged = new boolean[ROWS][COLS];
    private int[][] neighborMines = new int[ROWS][COLS];

    private JButton[][] buttons = new JButton[ROWS][COLS];
    private boolean gameOver = false;

    public MineSweeper() {
        setTitle("Minesweeper");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(ROWS, COLS));

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                JButton btn = new JButton();
                btn.setFont(new Font("Arial", Font.BOLD, 14));
                btn.setFocusable(false);
                btn.setMargin(new Insets(0, 0, 0, 0)); 

                final int row = r;
                final int col = c;

                btn.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        if (gameOver) return;

                        if (SwingUtilities.isLeftMouseButton(e)) {
                            handleLeftClick(row, col);
                        } else if (SwingUtilities.isRightMouseButton(e)) {
                            handleRightClick(row, col);
                        }
                    }
                });

                buttons[r][c] = btn;
                add(btn);
            }
        }

        placeMines();
        calculateNeighbors();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void placeMines() {
        Random rand = new Random();
        int placed = 0;

        while (placed < TOTAL_MINES) {
            int r = rand.nextInt(ROWS);
            int c = rand.nextInt(COLS);

            if (!mines[r][c]) {
                mines[r][c] = true;
                placed++;
            }
        }
    }

    private void calculateNeighbors() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (mines[r][c]) continue;

                int count = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int nr = r + dr;
                        int nc = c + dc;

                        if (nr >= 0 && nr < ROWS && nc >= 0 && nc < COLS) {
                            if (mines[nr][nc]) {
                                count++;
                            }
                        }
                    }
                }
                neighborMines[r][c] = count;
            }
        }
    }

    private void handleLeftClick(int r, int c) {
        if (revealed[r][c] || flagged[r][c]) return;

        if (mines[r][c]) {
            gameOver = true;
            revealAllMines();
            JOptionPane.showMessageDialog(this, "Game Over! You hit a mine.");
            return;
        }

        revealCell(r, c);
        checkWinCondition();
    }

    private void handleRightClick(int r, int c) {
        if (revealed[r][c]) return;

        flagged[r][c] = !flagged[r][c];
        buttons[r][c].setText(flagged[r][c] ? "F" : "");
        buttons[r][c].setForeground(Color.RED);
    }

    private void revealCell(int r, int c) {
        if (r < 0 || r >= ROWS || c < 0 || c >= COLS) return;
        if (revealed[r][c] || flagged[r][c]) return;

        revealed[r][c] = true;

        
        buttons[r][c].setBackground(Color.LIGHT_GRAY);
        buttons[r][c].setFocusPainted(false);

        if (neighborMines[r][c] > 0) {
            buttons[r][c].setText(String.valueOf(neighborMines[r][c]));
            setNumberColor(buttons[r][c], neighborMines[r][c]);

        } else {
            buttons[r][c].setText("");
            

            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (dr != 0 || dc != 0) {
                        revealCell(r + dr, c + dc);
                    }
                }
            }
        }
    }

    // Colors numbers like official Minesweeper
    private void setNumberColor(JButton btn, int count) {
        switch (count) {
            case 1 -> btn.setForeground(Color.BLUE);
            case 2 -> btn.setForeground(new Color(0, 128, 0)); 
            case 3 -> btn.setForeground(Color.RED);
            case 4 -> btn.setForeground(new Color(0, 0, 128)); 
            default -> btn.setForeground(Color.MAGENTA);
        }
    }

    private void revealAllMines() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (mines[r][c]) {
                    buttons[r][c].setText("*");
                    buttons[r][c].setBackground(Color.RED);
                }
            }
        }
    }

    private void checkWinCondition() {
        int unrevealedSafeCells = 0;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (!mines[r][c] && !revealed[r][c]) {
                    unrevealedSafeCells++;
                }
            }
        }

        if (unrevealedSafeCells == 0) {
            gameOver = true;
            JOptionPane.showMessageDialog(this, "Congratulations! You won!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MineSweeper());
    }
}