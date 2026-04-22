package com.passwordmanager;

import com.passwordmanager.dao.PasswordDAO;
import com.passwordmanager.model.PasswordEntry;

import java.util.List;

public class TestDAO {
    public static void main(String[] args) {
        PasswordDAO dao = new PasswordDAO();

        // 1️⃣ Добавяне на примерна парола
        dao.addPassword(new PasswordEntry("example.com", "user123", "mypassword"));

        // 2️⃣ Вземане на всички пароли
        List<PasswordEntry> passwords = dao.getAllPasswords();
        for (PasswordEntry p : passwords) {
            System.out.println(p.getSite() + " | " + p.getUsername() + " | " + p.getPassword());
        }
    }
}