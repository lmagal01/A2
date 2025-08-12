import javax.swing.*;
import java.awt.*;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Random;

/**
 * BoardHandler has an ArrayList of Squares that represent the files from a directory.
 * The createBoard function assigns a position and color to each square
 * and the makeOptimalSquare function creates  an optimal grid layout. The file name
 * is then printed on each square
 *
 *
 * @author Luis Magallon
 * @version 2.0
 */

public class BoardHandler extends JPanel {
    ArrayList<Square> grid = new ArrayList<>();
    private int rows, cols;
    private int[] fileSize;

    private String[] fileNames;

    public BoardHandler(String[] fileNames, int[] fileSize)
    {
        this.fileSize = fileSize;
        this.fileNames = fileNames;
    }
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int cellW = getWidth() / cols;
        int cellH = getHeight() / rows;
        FontMetrics font = g.getFontMetrics();
        for(Square s : grid)
        {
            int x = s.getCol() * cellW;
            int y = s.getRow() * cellH;
            if(s.getFileSize() < 10)
                g.setColor(Color.green);
            else if(s.getFileSize() >= 10 && s.getFileSize() <= 19)
                g.setColor(Color.yellow);
            else if(s.getFileSize() >= 20)
                g.setColor(Color.red);
            g.fillRect(x,y,cellW,cellH);
            g.setColor(Color.BLACK);
            g.drawRect(x,y,cellW,cellH);
            int textW = font.stringWidth(s.getFileName());
            int textX = x + (cellW-textW)/2;
            int textY = y + (cellH - font.getHeight())/2 + font.getAscent();
            g.drawString(s.getFileName(),textX,textY);

        }
    }

    public void createBoard(String[] fileNames, int[] fileSize)
    {
        int size = fileNames.length;
        makeOptimalSquare(size);


        for(int i = 0; i < size; i++)
        {
            int row = i / cols;
            int col = i % cols;
            grid.add(new Square(fileNames[i], fileSize[i], row, col));
        }
    }


    public void makeOptimalSquare(int n)
    {
        int row = 1;
        int col = n;
        int minDiff = n;

        for(int i = 1; i <= Math.ceil(Math.sqrt(n)); i++)
        {
            int c = (int)Math.ceil((double) n/i);
            int diff = Math.abs(i - c);

            if(i * c >= n && diff < minDiff)
            {
                row = i;
                col = c;
                minDiff = diff;
            }
        }
        this.rows = row;
        this.cols = col;
    }
    public ArrayList<Square> getGrid()
    {
        return grid;
    }



}