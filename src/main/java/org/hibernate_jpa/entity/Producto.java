package org.hibernate_jpa.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    @Column(name = "tipo_producto")
    private String tipoProducto;
    private Double precio;

    public Producto() {}

    public Producto(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipoProducto = tipo;
    }

    public Producto(Long id, String nombre, String tipo, Double precio) {
        this.id = id;
        this.nombre = nombre;
        this.tipoProducto = tipo;
        this.precio = precio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipo(String tipo) {
        this.tipoProducto = tipo;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Id: " + id + "\n"
                + "Nombre: " + nombre + "\n"
                + "Tipo de producto: " + tipoProducto + "\n"
                + "Precio: " + precio;
    }
}
