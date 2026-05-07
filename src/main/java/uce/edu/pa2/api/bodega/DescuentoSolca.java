package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(4)
public class DescuentoSolca implements Descuento {



       @Override
    public double aplicar(double valor) {

        System.out.println("APLICANDO SOLCA");
        double valorADescontar = valor * 0.15;

        return valor - valorADescontar;
    }

}
