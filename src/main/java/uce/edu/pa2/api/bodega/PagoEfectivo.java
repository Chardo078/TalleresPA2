package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PagoEfectivo implements PagoEstrategia {
    @Override
    public void realizar(double valor) {
        System.out.println("muestra pantalla DE COBRO EN EFECTIVO");
        System.out.println("Realizando cobro");
    }

   
}
