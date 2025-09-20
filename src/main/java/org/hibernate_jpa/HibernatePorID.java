package org.hibernate_jpa;

import jakarta.persistence.EntityManager;
import org.hibernate_jpa.entity.Cliente;
import org.hibernate_jpa.util.JpaUtil;

import java.util.Scanner;

public class HibernatePorID {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el id: ");
        Long id = sc.nextLong();
        EntityManager em = JpaUtil.getEntityManager();
        Cliente cliente = em.find(Cliente.class, id);
        System.out.println(cliente);

        Long id2 = 3L;

        Cliente cliente2 = em.find(Cliente.class, id2);
        System.out.println(cliente2);
        em.close();
    }
}
