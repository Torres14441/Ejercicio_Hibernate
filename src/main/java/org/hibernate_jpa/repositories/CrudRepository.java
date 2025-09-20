package org.hibernate_jpa.repositories;

import org.hibernate_jpa.entity.Cliente;

import java.util.List;

public interface CrudRepository<T>{
    List<T> listar();
    T porId(Long id);
    void guardar(T t);
    void eliminar(Long id);
}
