import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.*;

public class Lab04_7 {

    // กำหนดตัวแปร static เพื่อให้เข้าถึงได้จากทุกส่วน
    static int n1, n2, ans;
    static int count = 1;
    static int score = 0;
    static String symbol = "+";

    public static void main(String[] args) {
        // สร้างหน้าต่างหลัก
        JFrame win = new JFrame("Easy Math Quiz");
        win.setBounds(100, 100, 500, 300);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // สร้าง Panel สีชมพูตามในรูป
        JPanel subwin = new JPanel();
        subwin.setBackground(Color.PINK);
        subwin.setLayout(null); // ใช้ null layout เพื่อจัดวางตำแหน่งเอง
        win.add(subwin);

        // ส่วนแสดงจำนวนข้อ
        JLabel labelCount = new JLabel("Question " + count + " / 10");
        labelCount.setFont(new Font("Serif", Font.PLAIN, 20));
        labelCount.setBounds(20, 20, 150, 30);
        subwin.add(labelCount);

        // ส่วนแสดงโจทย์
        JLabel label1 = new JLabel();
        label1.setFont(new Font("Serif", Font.PLAIN, 40));
        label1.setBounds(150, 20, 50, 50);
        subwin.add(label1);

        JLabel labelOp = new JLabel(symbol);
        labelOp.setFont(new Font("Serif", Font.PLAIN, 40));
        labelOp.setBounds(200, 20, 50, 50);
        subwin.add(labelOp);

        JLabel label2 = new JLabel();
        label2.setFont(new Font("Serif", Font.PLAIN, 40));
        label2.setBounds(250, 20, 50, 50);
        subwin.add(label2);

        JLabel labelEqual = new JLabel("=");
        labelEqual.setFont(new Font("Serif", Font.PLAIN, 40));
        labelEqual.setBounds(310, 20, 50, 50);
        subwin.add(labelEqual);

        // ช่องใส่คำตอบ
        JTextField textField = new JTextField();
        textField.setFont(new Font("Serif", Font.PLAIN, 30));
        textField.setBounds(350, 25, 60, 45);
        subwin.add(textField);

        // ปุ่ม Check
        JButton btnCheck = new JButton("Check");
        btnCheck.setBounds(420, 30, 70, 30);
        subwin.add(btnCheck);

        // ส่วนแสดงสถานะ (Correct! / Wrong!)
        JLabel labelStatus = new JLabel("", SwingConstants.CENTER);
        labelStatus.setFont(new Font("Serif", Font.PLAIN, 30));
        labelStatus.setBounds(100, 80, 300, 50);
        subwin.add(labelStatus);

        // ฟังก์ชันสุ่มตัวเลข
        generateQuestion(label1, label2);

        // เหตุการณ์เมื่อกดปุ่ม Check
        btnCheck.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int userAns = Integer.parseInt(textField.getText());
                    if (userAns == ans) {
                        labelStatus.setText("Correct!");
                        score++;
                    } else {
                        labelStatus.setText("Wrong!");
                    }

                    if (count < 10) {
                        count++;
                        labelCount.setText("Question " + count + " / 10");
                        generateQuestion(label1, label2);
                        textField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(win, "Final Score: " + score + " / 10");
                        System.exit(0);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(win, "Please enter a number");
                }
            }
        });

        win.setVisible(true);
    }


    static void generateQuestion(JLabel l1, JLabel l2) {
        Random rand = new Random();
        n1 = rand.nextInt(10) + 1;
        n2 = rand.nextInt(10) + 1;
        ans = n1 + n2;
        l1.setText(String.valueOf(n1));
        l2.setText(String.valueOf(n2));
    }
}