package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
@Priority(1)
public class DescuentoIva implements Descuento{

       @Override
    public double aplicar(double valor) {

        System.out.println("APLICANDO IVA");
        double valorADescontar = valor * 0.15;

        return valor - valorADescontar;
    }

}
