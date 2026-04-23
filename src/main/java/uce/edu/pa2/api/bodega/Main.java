package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.pa2.api.EstadisticasVentasGlobales;
import uce.edu.pa2.api.ProcesadorVentaService;
import uce.edu.pa2.api.Venta;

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

        @Override

        public int run(String... args) {
            Venta v1 = new Venta("Richard Gonzaga", 70);

            this.procesadorVentaService.procesar(v1);

            Venta v2 = new Venta("Richard Gonzaga", 40);

            this.procesadorVentaService.procesar(v2);

            Venta v3 = new Venta("Richard Gonzaga", 20);

            this.procesadorVentaService.procesar(v3);

            this.estadisticasVentasGlobales.mostrarEstadisticasGlobales();

            return 0;

        }
    }
}
