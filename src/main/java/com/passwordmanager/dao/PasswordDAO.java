package com.passwordmanager.dao;

import com.passwordmanager.config.DatabaseConnection;
import com.passwordmanager.model.PasswordEntry;
import com.passwordmanager.service.EncryptionService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PasswordDAO {

    // Добавяне на нов запис
    public void addPassword(PasswordEntry entry) {
        String sql = "INSERT INTO password(site, username, password) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, entry.getSite());
            stmt.setString(2, entry.getUsername());
            // криптиране на паролата
            stmt.setString(3, EncryptionService.encrypt(entry.getPassword()));

            stmt.executeUpdate();
            System.out.println("Password added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Вземане на всички записи от базата
    public List<PasswordEntry> getAllPasswords() {
        List<PasswordEntry> passwords = new ArrayList<>();
        String sql = "SELECT * FROM password";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                PasswordEntry entry = new PasswordEntry();
                entry.setId(rs.getInt("id"));
                entry.setSite(rs.getString("site"));
                entry.setUsername(rs.getString("username"));
                // декриптиране на паролата
                entry.setPassword(EncryptionService.decrypt(rs.getString("password")));

                passwords.add(entry);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return passwords;
    }
}