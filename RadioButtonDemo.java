import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private ButtonGroup group;
    private JLabel pictureLabel;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);

        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        add(birdButton);
        add(catButton);
        add(dogButton);
        add(rabbitButton);
        add(pigButton);

        pictureLabel = new JLabel("Select an animal");
        add(pictureLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String animal = e.getActionCommand();
        JOptionPane.showMessageDialog(this, "You selected: " + animal);
        pictureLabel.setText("You selected: " + animal);
    }

    public static void main(String[] args) {
        new RadioButtonDemo();
    }
}
