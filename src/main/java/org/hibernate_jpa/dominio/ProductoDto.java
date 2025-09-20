package org.hibernate_jpa.dominio;

public class ProductoDto {
    private String nombre;
    private String tipo;

    public ProductoDto(String nombre, String Tipo) {
        this.nombre = nombre;
        this.tipo = Tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return " Nombre: " + nombre + "\n"
                + "Tipo de Producto: " +tipo + "\n";
    }
}
