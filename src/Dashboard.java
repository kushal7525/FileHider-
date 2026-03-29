import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import javax.swing.*;

public class Dashboard {

    public Dashboard() {

        JFrame frame = new JFrame("Secure File Hider 🔐");
        frame.setSize(450, 350);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // 🌙 Dark Background
        frame.getContentPane().setBackground(new Color(30, 30, 30));

        // 🔹 Title
        JLabel title = new JLabel("File Hider Dashboard");
        title.setBounds(100, 10, 300, 30);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(title);

        // 🔹 Password Label
        JLabel label = new JLabel("Enter Password:");
        label.setBounds(50, 60, 150, 30);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        frame.add(label);

        // 🔹 Password Field
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(200, 60, 150, 30);
        passwordField.setBackground(new Color(60, 60, 60));
        passwordField.setForeground(Color.WHITE);
        frame.add(passwordField);

        // 🔹 Progress Bar
        JProgressBar progressBar = new JProgressBar();
        progressBar.setBounds(50, 250, 350, 20);
        progressBar.setStringPainted(true);
        frame.add(progressBar);

        // 🔹 Encrypt Button
        JButton encryptBtn = new JButton("Encrypt File");
        encryptBtn.setBounds(100, 120, 200, 35);
        encryptBtn.setBackground(new Color(50, 50, 50));
        encryptBtn.setForeground(Color.WHITE);
        encryptBtn.setFocusPainted(false);
        frame.add(encryptBtn);

        // 🔹 Decrypt Button
        JButton decryptBtn = new JButton("Decrypt File");
        decryptBtn.setBounds(100, 170, 200, 35);
        decryptBtn.setBackground(new Color(50, 50, 50));
        decryptBtn.setForeground(Color.WHITE);
        decryptBtn.setFocusPainted(false);
        frame.add(decryptBtn);

        JFileChooser chooser = new JFileChooser();

        // 🔐 Encrypt Action
        encryptBtn.addActionListener((ActionEvent e) -> {

            String pass = new String(passwordField.getPassword());

            if (pass.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Enter Password!");
                return;
            }

            int res = chooser.showOpenDialog(frame);

            if (res == JFileChooser.APPROVE_OPTION) {

                File file = chooser.getSelectedFile();

                String outputDir = "C:\\Users\\hp\\Desktop\\Encrypted\\";
                new File(outputDir).mkdirs();

                String output = outputDir + file.getName() + ".enc";

                // Progress Start
                progressBar.setValue(0);

                FileManager.encrypt(file.getAbsolutePath(), output, pass);

                progressBar.setValue(100);

                JOptionPane.showMessageDialog(frame,
                        "File Encrypted Successfully!\nSaved at:\n" + output);
            }
        });

        // 🔓 Decrypt Action
        decryptBtn.addActionListener((ActionEvent e) -> {

            String pass = new String(passwordField.getPassword());

            if (pass.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Enter Password!");
                return;
            }

            int res = chooser.showOpenDialog(frame);

            if (res == JFileChooser.APPROVE_OPTION) {

                File file = chooser.getSelectedFile();

                String outputDir = "C:\\Users\\hp\\Desktop\\Decrypted\\";
                new File(outputDir).mkdirs();

                String output = outputDir + file.getName() + "_dec";

                // Progress Start
                progressBar.setValue(0);

                FileManager.decrypt(file.getAbsolutePath(), output, pass);

                progressBar.setValue(100);

                JOptionPane.showMessageDialog(frame,
                        "File Decrypted Successfully!\nSaved at:\n" + output);
            }
        });

        frame.setVisible(true);
    }
}