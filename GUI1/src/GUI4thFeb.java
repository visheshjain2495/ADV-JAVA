// Create a java GUI using swing with a button and text box
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class GUI4thFeb {
    public static void main(String[] args) {
        // Create a new JFrame
        JFrame frame = new JFrame("GUI Classwork 4th Feb");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);
        
        // Create a text box
        JTextField textField = new JTextField();
        textField.setBounds(50, 30, 200, 30);
        
        // Create a button
        JButton button = new JButton("Click Me");
        button.setBounds(100, 70, 100, 30);
        
        // Add action listener to the button
        button.addActionListener(e -> textField.setText("Button Clicked!"));
        
        // Add components to the frame
        frame.add(textField);
        frame.add(button);
        
        // Set layout to null and make the frame visible
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
