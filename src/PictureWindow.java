import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

// fenêtre qui affiche la photo du lieu (style ASCII) à côté du terminal
public class PictureWindow
{
    private static JFrame frame;
    private static JLabel label;

    public static void show(String placeName)
    {
        if (frame == null)
        {
            frame = new JFrame("B24 Cave Adventure");
            label = new JLabel();
            frame.add(label);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        }
        frame.setTitle("B24 Cave Adventure - " + placeName);
        label.setIcon(new ImageIcon("images/" + placeName + ".png"));
        frame.pack();
        frame.setVisible(true);
    }

    public static void close()
    {
        if (frame != null)
        {
            frame.dispose();
        }
    }
}
