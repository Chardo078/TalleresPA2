package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.ApplicationPath;

@ApplicationScoped
@Priority(6)
public class ImpuestoConsumosEspeciales implements Descuento {

    @Override
    public double aplicar(double valor) {

        System.out.println("APLICANDO ICE");
        double valorADescontar = valor * 0.03;

        return valor + valorADescontar;
    }




}
