package com.example.library;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    public void ensureSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS books (" +
                "id SERIAL PRIMARY KEY, " +
                "title VARCHAR(200) NOT NULL, " +
                "author VARCHAR(200) NOT NULL, " +
                "created_at TIMESTAMP DEFAULT NOW()" +
                ")";
        try (Connection c = DbUtil.getConnection();
             Statement st = c.createStatement()) {
            st.execute(sql);
        }
    }

    public void add(String title, String author) throws SQLException {
        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
        try (Connection c = DbUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, author);
            ps.executeUpdate();
        }
    }

    public List<Book> list() throws SQLException {
        String sql = "SELECT id, title, author FROM books ORDER BY id DESC";
        try (Connection c = DbUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Book> out = new ArrayList<>();
            while (rs.next()) {
                out.add(new Book(rs.getInt(1), rs.getString(2), rs.getString(3)));
            }
            return out;
        }
    }
}
