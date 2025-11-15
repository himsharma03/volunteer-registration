package com.volunteerapp;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class VolunteerForm extends JFrame {
    private JTextField nameField, emailField, phoneField;
    private JComboBox<String> roleBox;
    private JTextField availabilityField;
    private JLabel resumeLabel;
    private String resumePath = "";

    private DBHelper db;

    public VolunteerForm() {
        super("Event Volunteer Registration");
        db = new DBHelper();
        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 380);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8,8,8,8);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0;
        panel.add(new JLabel("Name:"), c);
        c.gridx = 1;
        nameField = new JTextField(25);
        panel.add(nameField, c);

        c.gridx = 0; c.gridy = 1;
        panel.add(new JLabel("Email:"), c);
        c.gridx = 1;
        emailField = new JTextField(25);
        panel.add(emailField, c);

        c.gridx = 0; c.gridy = 2;
        panel.add(new JLabel("Phone:"), c);
        c.gridx = 1;
        phoneField = new JTextField(15);
        panel.add(phoneField, c);

        c.gridx = 0; c.gridy = 3;
        panel.add(new JLabel("Role (Preferred):"), c);
        c.gridx = 1;
        roleBox = new JComboBox<>(new String[]{"Registration","Logistics","Stage","Hospitality","Tech Support","Other"});
        panel.add(roleBox, c);

        c.gridx = 0; c.gridy = 4;
        panel.add(new JLabel("Availability (dates/times):"), c);
        c.gridx = 1;
        availabilityField = new JTextField(25);
        panel.add(availabilityField, c);

        c.gridx = 0; c.gridy = 5;
        panel.add(new JLabel("Resume (optional):"), c);
        c.gridx = 1;
        JPanel resumePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        resumeLabel = new JLabel("No file chosen");
        JButton browse = new JButton("Browse");
        browse.addActionListener(e -> pickResume());
        resumePanel.add(resumeLabel);
        resumePanel.add(Box.createHorizontalStrut(10));
        resumePanel.add(browse);
        panel.add(resumePanel, c);

        c.gridx = 1; c.gridy = 6;
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JButton submit = new JButton("Submit");
        submit.addActionListener(e -> submitForm());
        JButton export = new JButton("Export CSV");
        export.addActionListener(e -> exportCSV());
        buttons.add(submit);
        buttons.add(Box.createHorizontalStrut(10));
        buttons.add(export);
        panel.add(buttons, c);

        add(panel);
    }

    private void pickResume() {
        JFileChooser chooser = new JFileChooser();
        int r = chooser.showOpenDialog(this);
        if (r == JFileChooser.APPROVE_OPTION) {
            File f = chooser.getSelectedFile();
            resumePath = f.getAbsolutePath();
            resumeLabel.setText(f.getName());
        }
    }

    private void submitForm() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String role = (String)roleBox.getSelectedItem();
        String availability = availabilityField.getText().trim();

        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and Email are required.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Volunteer v = new Volunteer(name, email, phone, role, availability, resumePath);
        boolean ok = db.insertVolunteer(v);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save. See console for errors.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        availabilityField.setText("");
        resumeLabel.setText("No file chosen");
        resumePath = "";
        roleBox.setSelectedIndex(0);
    }

    private void exportCSV() {
        List<Volunteer> list = db.getAllVolunteers();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No records to export.", "Export", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save CSV");
        int r = chooser.showSaveDialog(this);
        if (r == JFileChooser.APPROVE_OPTION) {
            File out = chooser.getSelectedFile();
            try (FileWriter fw = new FileWriter(out)) {
                fw.write("id,name,email,phone,role,availability,resume_path\n");
                for (Volunteer v : list) {
                    fw.write(String.format("%d,\"%s\",%s,%s,%s,%s\n",
                        v.getId(),
                        v.getName().replaceAll("\"","'"),
                        v.getEmail(),
                        v.getPhone(),
                        v.getRole(),
                        v.getAvailability()
                    ));
                }
                JOptionPane.showMessageDialog(this, "Exported to " + out.getAbsolutePath(), "Export", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Failed to export: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
