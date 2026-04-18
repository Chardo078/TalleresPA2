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


        @Inject
        private PedidoService1 pedidoService1;
        @Inject 
        private PagoEfectivo pagoEfectivo;
        @Inject
        private PagoTarjeta pagoTarjeta;
        


        @Override


        public int run(String... args) {

           

            Pedido pedido = new Pedido("Deyvi Pilataxi", "Libro", 3, "ragonzaga@uce.edu.ec");
            this.pedidoService1.registrar(pedido, pagoEfectivo);

            Pedido pedido2 = new Pedido("Deyvi Pilataxi", "Libro", 3, "");

            this.pedidoService1.registrar(pedido2, pagoTarjeta);

            

            return 0;
        }
    }
}

// pedido va a ser pagado con diferentes metodos de pago , tarjeta y cash
// el comrpobante va a ser un pdf digital y el otro
// comprobante fisicoy el otro va a ser un xml

//si el cliente tiene un destino registrado se envia un comprobante de tipo pdf
//si el cliete no tiene destino regist se envia comprobante de tipo fisico