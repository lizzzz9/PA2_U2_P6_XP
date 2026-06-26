package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.CorreoService;
import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Correo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String[] args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private FacturaService facturaService;
        @Inject
        public ReporteService reporteService;
        @Inject
        public CorreoService correoService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("----inicio del Sistema----");
            System.out.println("++FACTURA++");
            Factura f1 = new Factura();
            f1.setFecha(LocalDate.of(2026, 06, 24));
            f1.setNumero("ABCD-1234");
            f1.setRuc("1725549297");

            facturaService.guardar(f1);

            Factura facturaEncontrada = this.facturaService.buscarPorId(1);
            System.out.println("Factura Encontrada: " + facturaEncontrada + " " + facturaEncontrada.getId());

            System.out.println("++REPORTE++");
            Reporte r1 = new Reporte();
            r1.setTitulo("Entraga de trabajos");
            r1.setContenido("entregar el tabajo hasta la fecha limite");
            r1.setFechaGeneracion(LocalDate.of(2026, 06, 25));
            r1.setFormato("PDF");

            reporteService.guardar(r1);
            Reporte reporteEncontrado = this.reporteService.buscarPorId(1);
            System.out.println("Reporte Encontrado: "+reporteEncontrado+" "+reporteEncontrado.getId());

             System.out.println("++CORREO++");
             Correo c1 = new Correo();
             c1.setAsunto("Deber");
             c1.setDestinatario("Lizbeth Pulupa");
             c1.setMensaje("dia de entrega del deber 26 de Junio del 2026 ");
             c1.setFechaEnvio(LocalDate.of(2026,06,26));
             correoService.guardar(c1);

             Correo correoEncontrado = this.correoService.buscarPorId(1);
             System.out.println("Correo Encontrado: "+ correoEncontrado+" "+correoEncontrado.getId());

            return 0;

        }
    }

}
