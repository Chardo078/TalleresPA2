package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
@Priority(5)
public class ImpuestoRetencion implements Descuento{

       @Override
    public double aplicar(double valor) {

        System.out.println("APLICANDO RETENCION");
        double valorADescontar = valor * 0.02;

        return valor + valorADescontar;
    }


}
