package com.volunteerapp;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC driver not found. Put sqlite-jdbc jar in lib/ and add to classpath.");
        }
        SwingUtilities.invokeLater(() -> {
            VolunteerForm vf = new VolunteerForm();
            vf.setVisible(true);
        });
    }
}
