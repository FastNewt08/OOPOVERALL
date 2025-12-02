package A17BasicGUI;

import javax.swing.*;
import java.awt.event.*;

public class SimpleCalc {
    private JTextField txtInput1;
    private JPanel panelMain;
    private JTextField txtInput2;
    private JTextField txtAnswer;
    private JButton btnCompute;
    private JRadioButton rbMale;
    private JRadioButton rbFemale;
    private JCheckBox checkBox1;
    private JCheckBox checkBox2;
    private JButton button1;
    private JSpinner spinner1;
    private JList list1;
    private JComboBox comboBox1;
    private JTree tree1;

    public SimpleCalc() {
        btnCompute.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnCompute.setText("You have clicked me");
            }
        });
        btnCompute.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                //get the values from
                int num1 = Integer.parseInt(txtInput1.getText());
                int num2 = Integer.parseInt(txtInput2.getText());
                int sum = num1 + num2;
                txtAnswer.setText(Integer.toString(sum));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                System.out.println("pressed");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);
                System.out.println("released");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
                System.out.println("entered");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
                System.out.println("exited");
            }

            @Override
            public void mouseWheelMoved(MouseWheelEvent e) {
                super.mouseWheelMoved(e);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                super.mouseDragged(e);
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                super.mouseMoved(e);
            }
        });
        button1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                //check which is selected
                if(rbMale.isSelected()){
                    JOptionPane.showMessageDialog(null,"you are male");
                } else {
                    JOptionPane.showMessageDialog(null,"you are female");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame mainFrame = new JFrame("Simple Calculator");
        mainFrame.setContentPane(new SimpleCalc().panelMain);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.pack();
        mainFrame.setVisible(true);
    }
}
