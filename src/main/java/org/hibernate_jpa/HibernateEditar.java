package org.hibernate_jpa;

import jakarta.persistence.EntityManager;
import org.hibernate_jpa.entity.Cliente;
import org.hibernate_jpa.util.JpaUtil;

import javax.swing.*;

public class HibernateEditar {
    public static void main(String[] args) {
        EntityManager em = JpaUtil.getEntityManager();

        try{
            Long id = Long.valueOf(JOptionPane.showInputDialog("ingrese el id del cliente a modificar"));
            Cliente c = em.find(Cliente.class, id);

            String nombre = JOptionPane.showInputDialog("ingrese el nombre:");
            String apellido = JOptionPane.showInputDialog("ingrese apellido:");
            String pago = JOptionPane.showInputDialog("ingrese la forma pago:");
            em.getTransaction().begin();
            c.setNombre(nombre);
            c.setApellido(apellido);
            c.setFormaPago(pago);
            em.merge(c);
            em.getTransaction().commit();

            System.out.println(c);
        }catch(Exception e){
            em.getTransaction().rollback();
            System.out.println("Hubo un error");
            e.printStackTrace();
        }finally{
            em.close();
        }
    }
}
