package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
        @Inject
        private ClienteService clienteService;

        @Override
        public int run(String... args) {
            Cliente c = new Cliente();
            c.setNombre("Lizbeth");
            c.setCedula("1725549297");

            Pedido p1 = new Pedido();
            p1.setTotal(Double.valueOf(10));
            p1.setCliente(c);
            p1.setFecha(LocalDate.of(2026, 10, 10));

            Pedido p2 = new Pedido();
            p1.setTotal(Double.valueOf(100));
            p1.setCliente(c);
            p1.setFecha(LocalDate.of(2026, 1, 5));

            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(p1);
            pedidos.add(p2);

            c.setPedidos(pedidos);

            clienteService.crear(c);

            return 0;
        }
    }

}
