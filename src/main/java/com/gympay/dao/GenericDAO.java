package com.gympay.dao;

import java.sql.SQLException;
import java.util.List;

public interface GenericDAO<T> {
    T create(T entity) throws SQLException;
    T findById(int id) throws SQLException;
    List<T> findAll() throws SQLException;
    boolean update(T entity) throws SQLException;
    boolean delete(int id) throws SQLException;
}