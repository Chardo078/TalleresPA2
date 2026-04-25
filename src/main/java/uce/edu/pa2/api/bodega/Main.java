package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    @ApplicationScoped
    public static class App implements QuarkusApplication {

        @Inject
        private ProcesadorVentaService procesadorVentaService;
        @Inject
        private EstadisticasVentasGlobales estadisticasVentasGlobales;

        @Inject
        private ProcesadorVentaService1 procesador1;

        @Inject
        private ProcesadorVentaEnLineaService procesadorVentaEnLineaService;

        @Override

        public int run(String... args) {
            Venta v1 = new Venta("Richard Gonzaga", 70);

            this.procesadorVentaService.procesar(v1);

            Venta v2 = new Venta("Richard Gonzaga", 40);

            this.procesadorVentaService.procesar(v2);

            Venta v3 = new Venta("Richard Gonzaga", 20);

            this.procesador1.procesar(v3);

            Venta v4 = new Venta("Richard Gonzaga", 20);

            this.procesador1.procesar(v4);


            Venta v5 = new Venta("Richard Gonzaga", 50);

            this.procesadorVentaEnLineaService.procesar(v5);

            this.estadisticasVentasGlobales.mostrarEstadisticasGlobales();

            return 0;

        }
    }
}
