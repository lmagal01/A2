
import java.awt.*;

/**
 * Square represents a file with a position (row and column), filename, and file size
 * on a grid
 *
 * @author Luis Magallon
 * @version 2.0
 */
public class Square {
    private String fileName;
    private int row;
    private int col;
    private int fileSize;

    public Square(String fileName, int fileSize, int row, int col)
    {
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.row = row;
        this.col = col;
    }
    @Override
    public String toString(){
        return String.format("(%d, %d) %s : %d", row,col,fileName, fileSize);
    }
    public int getCol(){
        return this.col;
    }
    public String getFileName(){
        return fileName;
    }

    public int getRow(){
        return row;
    }
    public int getFileSize(){
        return fileSize;
    }



}
