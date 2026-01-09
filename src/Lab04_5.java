import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab04_5 {
    public static void main(String[] args) {

        // สุ่มตัวเลขสองจำนวน
        int n1 = (int)(Math.random() * 10);
        int n2 = (int)(Math.random() * 10);
        int ans = n1 + n2;

        // สร้างหน้าต่างหลัก
        JFrame win = new JFrame("Easy Math Quiz");
        win.setBounds(100, 100, 500, 300);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // สร้าง Panel และตั้งพื้นหลังเป็นสีชมพู
        JPanel subwin = new JPanel();
        subwin.setBackground(Color.PINK);
        subwin.setLayout(new FlowLayout()); // จัดวางเรียงกัน

        // ฟอนต์สำหรับข้อความ
        Font myFont = new Font("Serif", Font.PLAIN, 40);

        // ตัวเลขตัวแรก
        JLabel label1 = new JLabel("" + n1);
        label1.setFont(myFont);
        subwin.add(label1);

        // เครื่องหมาย +
        JLabel labelPlus = new JLabel(" + ");
        labelPlus.setFont(myFont);
        subwin.add(labelPlus);

        // ตัวเลขตัวที่สอง
        JLabel label2 = new JLabel("" + n2);
        label2.setFont(myFont);
        subwin.add(label2);

        // เครื่องหมาย =
        JLabel labelEqual = new JLabel(" = ");
        labelEqual.setFont(myFont);
        subwin.add(labelEqual);

        // ช่องพิมพ์คำตอบ
        JTextField answerField = new JTextField(3);
        answerField.setFont(myFont);
        subwin.add(answerField);

        // ปุ่มตรวจคำตอบ
        JButton checkBtn = new JButton("Check");
        subwin.add(checkBtn);

        // ข้อความแสดงผล (เช่น Excellent!)
        JLabel resultLabel = new JLabel("");
        resultLabel.setFont(myFont);
        subwin.add(resultLabel);

        // ใส่ Action ให้ปุ่ม
        checkBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int userAns = Integer.parseInt(answerField.getText());
                    if (userAns == ans) {
                        resultLabel.setText("Excellent!");
                    } else {
                        resultLabel.setText("Try Again");
                    }
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Error");
                }
            }
        });

        win.add(subwin);
        win.setVisible(true);
    }
}