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

        private ProcesadorVentaServiceTiempo procesadorVentaServicetiempo;
       @Inject
       private EstadisticasVentasGlobales estadisticasVentasGlobales;


        @Inject
        private InventarioService is;

        //@Inject
        //private ProcesadorVentaEnLineaService procesadorVentaEnLineaService;

        @Override

        public int run(String... args) {
            Venta v1 = new Venta("Richard Gonzaga", 70);

            this.procesadorVentaServicetiempo.procesar(v1);

            //this.procesadorVentaServicetiempo.reprocesar(v1);

            this.is.registrarInventario(v1);

         

            this.estadisticasVentasGlobales.mostrarEstadisticasGlobales();

            return 0;

        }
    }
}
