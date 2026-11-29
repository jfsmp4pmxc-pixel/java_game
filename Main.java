import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;


public class Main extends JPanel {
    
    public Main() {
        setPreferredSize(new Dimension(1000, 600));
        setBackground(new Color.GREEN);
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
        Main main = new Main();
        frame.add(main);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    // ĐIỂM BẮT ĐẦU
    public static void main(String[] args) {
        System.out.println("hello world!!!");
        createWindow(); //tạo cửa sổ game    
        System.out.println("hello world!!!");
        
    }
}
