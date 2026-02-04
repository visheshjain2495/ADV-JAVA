import java.awt.event.*;
import javax.swing.*;

class Test20 extends JFrame implements ActionListener {
    private JTextField txt;

    Test20() {
        JButton btn = new JButton("This is a button");
        btn.setBounds(100, 200, 500, 100);
        JLabel lbl = new JLabel("email");
        lbl.setBounds(100, 400, 100, 100);
        txt = new JTextField();
        txt.setBounds(100, 600, 100, 100);
        add(lbl);
        add(btn);
        add(txt);
        btn.addActionListener(this);
        setLayout(null);
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String n = txt.getText();
        System.out.println(n);
    }

    public static void main(String[] args) {
        new Test20();
    }
}