import java.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class MineSweeper extends JFrame
{
    private static final int ROWS = 10;
    private static final int COLS = 20;
    private static final int TOTAL_MINES = 10;

    private boolean[][] mines = new boolean[ROWS][COLS];
    private boolean[][] revealed = new boolean[ROWS][COLS];
    private boolean[][] flagged = new boolean[ROWS][COLS];
    private int[][] neighbourmines = new int[ROWS][COLS];
    
    private JButton[][] = new JButton[ROWS][COLS];
    private boolean gameOver = false;


}

