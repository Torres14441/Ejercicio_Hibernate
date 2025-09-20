package org.hibernate_jpa;

import jakarta.persistence.EntityManager;
import org.hibernate_jpa.dominio.ProductoDto;
import org.hibernate_jpa.entity.Producto;
import org.hibernate_jpa.util.JpaUtil;
import java.util.List;
import java.util.Scanner;

public class HibernateQLProducto {
    public static void main(String[] args) {
        EntityManager em = JpaUtil.getEntityManager();
        Scanner sc = new Scanner(System.in);

        System.out.println("====== Consultar todos los productos =======");
        List<Producto> productos = em.createQuery("select p from Producto p", Producto.class)
                .getResultList();
        productos.forEach(System.out::println);

        System.out.println("====== Consulta por id ======");
        Producto producto = em.createQuery("select p from Producto p where p.id=:id", Producto.class)
                .setParameter("id", 1L)
                .getSingleResult();
        System.out.println(producto);

        System.out.println("====== Consulta para devolver un objeto de una clase personalizada ======");
        List<ProductoDto> productoDtos = em.createQuery("select new org.hibernate_jpa.dominio.ProductoDto(p.nombre,p.tipoProducto) from Producto p",ProductoDto.class)
                .getResultList();
        productoDtos.forEach(System.out::println);

        System.out.println("====== Crear un Producto ======");
        System.out.println("Ingrese el nombre del producto:");
        String nombre = sc.nextLine();
        System.out.println("Ingrese el tipo de producto:");
        String tipoProducto = sc.nextLine();
        System.out.println("Ingrese el precio del producto:");
        Double precioProducto = sc.nextDouble();
        try{
            em.getTransaction().begin();
            Producto p = new Producto();
            p.setNombre(nombre);
            p.setTipo(tipoProducto);
            p.setPrecio(precioProducto);
            em.persist(p);
            em.getTransaction().commit();

            System.out.println("El cliente se ha registrado con exito");

        }catch (Exception e){
            em.getTransaction().rollback();
            e.printStackTrace();
        }

        System.out.println("====== Eliminar ======");
        System.out.println("Ingrese el id del producto a eliminar:");
        Long id = sc.nextLong();
        try{
            Producto produ = em.find(Producto.class, id);
            em.getTransaction().begin();
            em.remove(produ);
            em.getTransaction().commit();
            System.out.println("===== Lista actualizada ======");
            productos.forEach(System.out::println);
        }catch (Exception e){
            em.getTransaction().rollback();
            e.printStackTrace();
        }finally {
            em.close();
        }




    }
}
