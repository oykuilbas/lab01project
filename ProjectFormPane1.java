package java01project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPane1 extends JPanel {
    private JTextField txtProjectName, txtTeamLeader, txtStartDate;
    private JComboBox<String> comboTeamSize, comboProjectType;
    private JButton btnSave, btnClear;

    public ProjectFormPane1() {
        setLayout(new GridLayout(6, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(new JLabel("Project Name:"));
        txtProjectName = new JTextField();
        add(txtProjectName);

        add(new JLabel("Team Leader:"));
        txtTeamLeader = new JTextField();
        add(txtTeamLeader);

        add(new JLabel("Team Size:"));
        String[] sizes = {"1-3", "4-6", "7-10", "10+"};
        comboTeamSize = new JComboBox<>(sizes);
        add(comboTeamSize);

        add(new JLabel("Project Type:"));
        String[] types = {"Web", "Mobile", "Desktop", "API"};
        comboProjectType = new JComboBox<>(types);
        add(comboProjectType);

        add(new JLabel("Start Date (DD/MM/YYYY):"));
        txtStartDate = new JTextField();
        add(txtStartDate);

        btnSave = new JButton("Save");
        btnClear = new JButton("Clear");
        add(btnSave);
        add(btnClear);

        btnSave.addActionListener(e -> saveToFile());
        btnClear.addActionListener(e -> clearFields());
    }

    private void saveToFile() {
        if (txtProjectName.getText().isEmpty() || txtTeamLeader.getText().isEmpty() || txtStartDate.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun!", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("projects.txt", true))) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
            
            writer.write("=== Project Entry ===\n");
            writer.write("Project Name : " + txtProjectName.getText() + "\n");
            writer.write("Team Leader  : " + txtTeamLeader.getText() + "\n");
            writer.write("Team Size    : " + comboTeamSize.getSelectedItem() + "\n");
            writer.write("Project Type : " + comboProjectType.getSelectedItem() + "\n");
            writer.write("Start Date   : " + txtStartDate.getText() + "\n");
            writer.write("Record Time  : " + timestamp + "\n");
            writer.write("======\n\n");

            JOptionPane.showMessageDialog(this, "Başarıyla kaydedildi!", "Başarılı", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Dosya yazma hatası!", "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtProjectName.setText("");
        txtTeamLeader.setText("");
        txtStartDate.setText("");
        comboTeamSize.setSelectedIndex(0);
        comboProjectType.setSelectedIndex(0);
    }
}