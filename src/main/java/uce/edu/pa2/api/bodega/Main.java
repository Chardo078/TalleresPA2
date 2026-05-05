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

        private ProcesadorCompraService compraService;

        // @Inject
        // private ProcesadorVentaEnLineaService procesadorVentaEnLineaService;

        @Override

        public int run(String... args) {

            Compra comp1 = new Compra("Richard", Double.valueOf(100), null);
            this.compraService.procesar(comp1);

            Compra comp2 = new Compra("Jose", Double.valueOf(1200), null);
            this.compraService.procesar(comp2);


            return 0;
        }
    }
}
