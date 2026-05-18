package com.gympay.dao;

import com.gympay.config.DatabaseConfig;
import com.gympay.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements GenericDAO<Cliente> {

    // Validaciones idénticas a las reales
    public static boolean isValidDNI(String dni) {
        return dni != null && dni.matches("\\d{6,12}");
    }

    public static boolean isValidName(String name) {
        return name != null && name.matches("^[A-Za-zÁ-ÖØ-öø-ÿÑñ\\s']{2,}$");
    }

    @Override
    public Cliente create(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clients (dni, name, email, phone, address, notes, photo_url) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cliente.getDni().trim());
            stmt.setString(2, cliente.getName().trim());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getPhone());
            stmt.setString(5, cliente.getAddress());
            stmt.setString(6, cliente.getNotes());
            stmt.setString(7, cliente.getPhotoUrl());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                cliente.setId(rs.getInt(1));
            }
            return cliente;
        }
    }

    @Override
    public Cliente findById(int id) throws SQLException {
        String sql = "SELECT * FROM clients WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection()
                .prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapCliente(rs);
            }
        }
        return null;
    }

    @Override
    public List<Cliente> findAll() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clients ORDER BY id";
        try (Statement stmt = DatabaseConfig.getInstance().getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapCliente(rs));
            }
        }
        return lista;
    }

    @Override
    public boolean update(Cliente cliente) throws SQLException {
        String sql = "UPDATE clients SET dni = ?, name = ?, email = ?, phone = ?, address = ?, notes = ?, photo_url = ? WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection()
                .prepareStatement(sql)) {
            stmt.setString(1, cliente.getDni().trim());
            stmt.setString(2, cliente.getName().trim());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getPhone());
            stmt.setString(5, cliente.getAddress());
            stmt.setString(6, cliente.getNotes());
            stmt.setString(7, cliente.getPhotoUrl());
            stmt.setInt(8, cliente.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM clients WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection()
                .prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    // Método auxiliar para comprobar DNI duplicado
    public boolean existsByDni(String dni, Integer excludeId) throws SQLException {
        String sql = "SELECT id FROM clients WHERE dni = ?";
        if (excludeId != null) sql += " AND id != ?";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection().prepareStatement(sql)) {
            stmt.setString(1, dni.trim());
            if (excludeId != null) stmt.setInt(2, excludeId);
            return stmt.executeQuery().next();
        }
    }

    private Cliente mapCliente(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setId(rs.getInt("id"));
        c.setDni(rs.getString("dni"));
        c.setName(rs.getString("name"));
        c.setEmail(rs.getString("email"));
        c.setPhone(rs.getString("phone"));
        c.setAddress(rs.getString("address"));
        c.setNotes(rs.getString("notes"));
        c.setPhotoUrl(rs.getString("photo_url"));
        c.setStatus(rs.getString("status"));
        return c;
    }
}