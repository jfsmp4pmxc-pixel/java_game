import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;


public class Main extends JPanel implements ActionListener, KeyListener {
    int x = 100;
    int y = 100;      
    
    public Main() {
        setPreferredSize(new Dimension(1000, 600));
        setBackground(Color.GREEN);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.drawString("hello world!", x, y);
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
    
    @Override
    public void actionPerformed(ActionEvent e) {
        // code xử lý mỗi khi Timer tick
    }
    
    //hàm nhận sự kiện bàn phím
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_W) {
            y = y - 50;
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        //khi nhả phím
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        //gõ ký tự
    }
    
    // ĐIỂM BẮT ĐẦU
    public static void main(String[] args) {
        System.out.println("hello world!!!");
        createWindow(); //tạo cửa sổ game    
        System.out.println("hello world!!!");
        
    }
}
