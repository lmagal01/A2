
import javiergs.tulip.GitHubHandler;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

/**
 * Main creates the JFrame and Jpanels that are used to
 * enter the Github folder url and display the squares with their filename
 */

public class Main extends JFrame implements ActionListener {
    private String[] fileNames;
    private int[] fileSize;
    private JTextField entryBox;
    private BoardHandler board;
    private JButton ok;

    public static void main(String[] args) throws IOException {
        Main main = new Main();
        main.setSize(800, 600);
        main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        main.setTitle("Assignment2");
        main.setVisible(true);
    }


    public Main() throws IOException {
        System.out.println("This is the file reader program\n");

        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        entryBox = new JTextField( 32);
        ok = new JButton("OK");
        entryBox.setFont(new Font("Times New Roman",Font.CENTER_BASELINE,20));
        p1.add(entryBox);
        p1.add(ok);
        add(p1,BorderLayout.NORTH);


        ok.addActionListener(this);




    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if("OK".equals(e.getActionCommand())){
            String url = entryBox.getText();
            FileHandler fh = new FileHandler();
            try {
                fileNames = fh.readFileNames(url);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            try {
                fileSize = fh.getFileSize(fileNames);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
        if(board!=null){
            remove(board);
        }

        if(fileNames != null) {
            board = new BoardHandler(fileNames,fileSize);
            BorderLayout bl = new BorderLayout();
            board.createBoard(fileNames, fileSize);
            add(board, BorderLayout.CENTER);
            revalidate();
            repaint();
            for(Square sq : board.getGrid()){
                System.out.println((sq.toString()));
            }
        }
        else{
            System.out.println("Nothing prints yet\n");
        }
    }
}
