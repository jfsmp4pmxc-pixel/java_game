import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;


public class Game extends JPanel {
    
    public Game() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(new Color(30, 30, 40));
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.drawString("hello world!", 100, 100);
    }
    
    //hàm khởi tạo cửa sổ
    static void createWindow() {
        JFrame frame = new JFrame("(c) Twoo! Studio");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Game game = new Game();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    class
    
    // ĐIỂM BẮT ĐẦU
    public static void main(String[] args) {
        createWindow(); //tạo cửa sổ game    
    }
}
