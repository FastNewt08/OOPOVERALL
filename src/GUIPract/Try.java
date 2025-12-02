package GUIPract;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class Try {
    private JTextField txtInput01;
    private JTextField txtInput02;
    private JTextField txtAnswer;
    private JButton btnCompute;
    private JPanel panelMain;
    private JRadioButton rbMale;
    private JRadioButton rbFemale;
    private JCheckBox checkBox1;
    private JCheckBox checkBox2;
    private JTree tree1;
    private JSpinner spinner1;
    private JList list1;
    private JComboBox comboBox1;
    private JButton button1;

    public Try (){

        btnCompute.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);

                int num1 = Integer.parseInt(txtInput01.getText());
                int num2 = Integer.parseInt(txtInput02.getText());

                int total = num1 + num2;
                txtAnswer.setText(Integer.toString(total));
            }

            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);

                System.out.println("Pressed");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                super.mouseReleased(e);

                System.out.println("Released");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                super.mouseEntered(e);
                System.out.println("Entered");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                super.mouseExited(e);
                System.out.println("Exited");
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

                if (rbMale.isSelected()){
                    JOptionPane.showMessageDialog(null, "You are Male");
                } else {
                    JOptionPane.showMessageDialog(null, "You are Female");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Try Calculator");
        frame.setContentPane(new Try().panelMain);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
