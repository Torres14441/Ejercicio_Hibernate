package org.hibernate_jpa;

import jakarta.persistence.EntityManager;
import org.hibernate_jpa.entity.Cliente;
import org.hibernate_jpa.services.ClienteService;
import org.hibernate_jpa.services.ClienteServiceImpl;
import org.hibernate_jpa.util.JpaUtil;

import java.util.List;
import java.util.Optional;

public class HibernateCrudService {
    public static void main(String[] args) {
        EntityManager em = JpaUtil.getEntityManager();
        ClienteService service = new ClienteServiceImpl(em);

        System.out.println("=========== Listar ===========");
        List<Cliente> clientes = service.listar();
        clientes.forEach(System.out::println);

        System.out.println("=========== obtener por id ===========");
        Optional<Cliente> optionalCliente = service.porId(1L);
        optionalCliente.ifPresent(System.out::println);

        System.out.println("=========== insertar nuevo cliente ===========");
        Cliente cliente = new Cliente();
        cliente.setNombre("Luci");
        cliente.setApellido("Mena");
        cliente.setFormaPago("paypal");

        service.guardar(cliente);
        System.out.println("Cliente guardado con exito");
        service.listar().forEach(System.out::println);


        System.out.println("======== editar cliente ===========");
        Long id = cliente.getId();
        optionalCliente = service.porId(id);
        optionalCliente.ifPresent(c ->{
            c.setFormaPago("mercado pago");
            service.guardar(c);
            System.out.println("Cliente editado con exito!");
            service.listar().forEach(System.out::println);

        });

        System.out.println("========= eliminar cliente ===========");
        id = cliente.getId();
        optionalCliente = service.porId(id);
        optionalCliente.ifPresent(c ->{
            service.eliminar(c.getId());
            System.out.println("Cliente eliminado con exito!");
            service.listar().forEach(System.out::println);
        });


        em.close();

    }
}
