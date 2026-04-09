package com.example.lab7_stars.repository;

import java.util.List;

public interface IDataAccessESS<T> {
    boolean createESS(T objectESS);
    boolean updateESS(T objectESS);
    boolean deleteESS(T objectESS);
    T findByIdESS(int idESS);
    List<T> findAllESS();
}