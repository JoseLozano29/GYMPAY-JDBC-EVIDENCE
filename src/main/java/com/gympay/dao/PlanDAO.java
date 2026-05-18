package com.gympay.dao;

import com.gympay.config.DatabaseConfig;
import com.gympay.model.Plan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlanDAO implements GenericDAO<Plan> {

    @Override
    public Plan create(Plan plan) throws SQLException {
        String sql = "INSERT INTO plans (name, price, duration_days, description) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, plan.getName().trim());
            stmt.setDouble(2, plan.getPrice());
            stmt.setInt(3, plan.getDurationDays());
            stmt.setString(4, plan.getDescription());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                plan.setId(rs.getInt(1));
            }
            return plan;
        }
    }

    @Override
    public Plan findById(int id) throws SQLException {
        String sql = "SELECT * FROM plans WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection()
                .prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapPlan(rs);
            }
        }
        return null;
    }

    @Override
    public List<Plan> findAll() throws SQLException {
        List<Plan> lista = new ArrayList<>();
        String sql = "SELECT * FROM plans ORDER BY price ASC";
        try (Statement stmt = DatabaseConfig.getInstance().getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapPlan(rs));
            }
        }
        return lista;
    }

    @Override
    public boolean update(Plan plan) throws SQLException {
        String sql = "UPDATE plans SET name = ?, price = ?, duration_days = ?, description = ? WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection()
                .prepareStatement(sql)) {
            stmt.setString(1, plan.getName().trim());
            stmt.setDouble(2, plan.getPrice());
            stmt.setInt(3, plan.getDurationDays());
            stmt.setString(4, plan.getDescription());
            stmt.setInt(5, plan.getId());
            return stmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM plans WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConfig.getInstance().getConnection()
                .prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    private Plan mapPlan(ResultSet rs) throws SQLException {
        Plan p = new Plan();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setPrice(rs.getDouble("price"));
        p.setDurationDays(rs.getInt("duration_days"));
        p.setDescription(rs.getString("description"));
        return p;
    }
}