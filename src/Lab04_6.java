import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Lab04_6 {
    public static void main(String[] args) {
        // 1. สุ่มตัวเลข 2 จำนวน (0-9)
        int n1 = (int) (Math.random() * 10);
        int n2 = (int) (Math.random() * 10);

        // 2. สุ่มเครื่องหมาย (0 = +, 1 = -, 2 = *)
        int opType = (int) (Math.random() * 3);
        String opSymbol = "";
        int ans = 0;

        if (opType == 0) {
            opSymbol = " + ";
            ans = n1 + n2;
        } else if (opType == 1) {
            opSymbol = " - ";
            ans = n1 - n2;
        } else {
            opSymbol = " * ";
            ans = n1 * n2;
        }

        // --- ส่วนการสร้าง GUI ---
        JFrame frame = new JFrame("Easy Math Quiz");
        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 182, 182)); // สีชมพูอ่อนตามรูป
        panel.setLayout(null);

        Font myFont = new Font("Serif", Font.BOLD, 40);

        // แสดงโจทย์ (เช่น 7 * 3 =)
        JLabel lblQuest = new JLabel(n1 + opSymbol + n2 + " = ");
        lblQuest.setBounds(50, 40, 200, 50);
        lblQuest.setFont(myFont);
        panel.add(lblQuest);

        // ช่องพิมพ์คำตอบ
        JTextField txtAns = new JTextField();
        txtAns.setBounds(230, 40, 100, 50);
        txtAns.setFont(myFont);
        panel.add(txtAns);

        // ปุ่มตรวจคำตอบ
        JButton btnCheck = new JButton("Check");
        btnCheck.setBounds(340, 45, 80, 40);
        panel.add(btnCheck);

        // เลเบลแสดงผลลัพธ์ (Excellent! / Wrong!)
        JLabel lblResult = new JLabel("");
        lblResult.setBounds(430, 40, 250, 50);
        lblResult.setFont(new Font("Serif", Font.BOLD, 40));
        panel.add(lblResult);

        // ตัวแปร final สำหรับเรียกใช้ใน ActionPerformed
        final int finalAns = ans;

        // การทำงานเมื่อกดปุ่ม
        btnCheck.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int userAns = Integer.parseInt(txtAns.getText());
                    if (userAns == finalAns) {
                        lblResult.setText("Excellent!");
                        lblResult.setForeground(new Color(0, 100, 0)); // สีเขียวเข้ม
                    } else {
                        lblResult.setText("Wrong!");
                        lblResult.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {
                    lblResult.setText("Error!");
                    lblResult.setForeground(Color.ORANGE);
                }
            }
        });

        frame.add(panel);
        frame.setSize(700, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}