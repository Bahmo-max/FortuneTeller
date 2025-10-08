import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {
    private final JTextArea textArea;
    private final ArrayList<String> fortunes;
    private int lastFortuneIndex = -1;
    private final Random random = new Random();

    public FortuneTellerFrame() {
        setTitle("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int width = (int) (screenSize.width * 0.75);
        int height = (int) (screenSize.height * 0.75);
        setSize(width, height);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        ImageIcon originalIcon = new ImageIcon(getClass().getResource("/fortune.jpg"));
        Image scaledImage = originalIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(scaledImage);
        JLabel titleLabel = new JLabel("Fortune Teller", icon, JLabel.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 40));
        titleLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        titleLabel.setVerticalTextPosition(SwingConstants.BOTTOM);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        topPanel.add(titleLabel);

        textArea = new JTextArea(10, 40);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        JButton readButton = new JButton("Read My Fortune!");
        readButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        JButton quitButton = new JButton("Quit");
        quitButton.setFont(new Font("SansSerif", Font.BOLD, 20));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(readButton);
        bottomPanel.add(quitButton);

        fortunes = new ArrayList<>();
        fortunes.add("You will be awesome today");
        fortunes.add(" The teacher will throw a surprise exam that you did not study for and you left your calculator at home");
        fortunes.add("You will go to New York for thanksgiving ");
        fortunes.add("You can watch Avengers Doomsday Early");
        fortunes.add("You will be assigned the best group and complete your assignment 2 days before the due date");
        fortunes.add("You body swapped with your sibling ");
        fortunes.add("You will have the abilities of Superman");
        fortunes.add("You will trip and fall in front of everyone ");
        fortunes.add("You will wake up early and not miss class");
        fortunes.add("A random Zoom update will save your grade.");
        fortunes.add("Someone will share snacks with you soon!");
        fortunes.add("All your assignments are done before friday ");

        readButton.addActionListener(e -> showRandomFortune());
        quitButton.addActionListener(e -> System.exit(0));

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void showRandomFortune() {
        int index;
        do {
            index = random.nextInt(fortunes.size());
        } while (index == lastFortuneIndex);
        lastFortuneIndex = index;
        textArea.append(fortunes.get(index) + "\n");
    }
}
