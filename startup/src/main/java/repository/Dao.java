/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import java.util.List;

/**
 *
 * @author 46763
 */
public interface Dao <T>{
    T getById (int id);
    List<T> findAll();
    T save (T t);
    T delete(int id);
    
    
}
