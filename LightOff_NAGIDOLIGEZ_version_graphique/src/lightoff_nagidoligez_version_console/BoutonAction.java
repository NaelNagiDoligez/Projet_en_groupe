package lightoff_nagidoligez_version_console;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

public class BoutonAction extends JButton {

    private boolean hover = false;

    public BoutonAction(String text) {
        super(text);

        
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setFont(new Font("Segoe UI", Font.BOLD, 14));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setMargin(new Insets(8, 10, 8, 10));

        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            @Override public void mouseExited(MouseEvent e)  { hover = false; repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        Color base = new Color(235, 238, 242);
        Color over = new Color(220, 226, 233);
        Color press = new Color(200, 208, 218);

        Color bg = getModel().isPressed() ? press : (hover ? over : base);

        g2.setColor(bg);
        g2.fillRoundRect(0, 0, w - 1, h - 1, 16, 16);

        g2.setColor(new Color(150, 160, 170));
        g2.drawRoundRect(0, 0, w - 1, h - 1, 16, 16);

        g2.dispose();
        super.paintComponent(g); // dessine le texte
    }
}
