package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    @ApplicationScoped
    public static class App implements QuarkusApplication {

        // @Inject
        // private PedidoService1 pedidoService1;
        // @Inject
        // private PagoEfectivo pagoEfectivo;
        // @Inject
        // private PagoTarjeta pagoTarjeta;
        @Inject
        private AmbitoAplicacion ambitoAplicacion;

        @Inject
        private ClaseIntermedia claseIntermedia;

        @Inject
        private AmbitoRequest ambitoRequest;

        @Inject
        private AmbitoInject ambitoInject;

        @Inject
        private AmbitoSingleton ambitoSingleton;

        @Override

        public int run(String... args) {

            // Pedido pedido = new Pedido("Deyvi Pilataxi", "Libro", 3,
            // "ragonzaga@uce.edu.ec");
            // this.pedidoService1.registrar(pedido, pagoEfectivo);

            // Pedido pedido2 = new Pedido("Deyvi Pilataxi", "Libro", 3, "");

            // this.pedidoService1.registrar(pedido2, pagoTarjeta);

            this.ambitoAplicacion.incrementar();
            this.ambitoAplicacion.incrementar();
            int valor = this.ambitoAplicacion.incrementar();
            System.out.println("Valor del contador: " + valor);

            this.claseIntermedia.imprimirObjetoValor();

            // System.out.println("ambito request: " + this.ambitoRequest.incrementar());
            // System.out.println("ambito request: " + this.ambitoRequest.incrementar());
            // System.out.println("ambito request: " + this.ambitoRequest.incrementar());
            System.out.println("ambito inject: ");
            System.out.println(this.ambitoInject.incrementar());
            System.out.println(this.ambitoInject.incrementar());
            System.out.println(this.ambitoInject.incrementar());

            this.claseIntermedia.imprimirObjetoValorInject();
            
            System.out.println("ambito singleton: ");
            System.out.println(this.ambitoSingleton.incrementar());
            System.out.println(this.ambitoSingleton.incrementar());
            System.out.println(this.ambitoSingleton.incrementar());
            
            this.claseIntermedia.imprimirObjetoValorSingleton();
            
            
            return 0;

        }
    }
}

