package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PagoTarjeta  implements PagoEstrategia {
    @Override
    public void realizar(double valor) {
        System.out.println("muestra pantalla donde pide los datos de la tarjeta");
        System.out.println("Realizando cobro");
    }   

}
