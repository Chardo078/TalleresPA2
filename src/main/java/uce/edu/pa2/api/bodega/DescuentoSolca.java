package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoSolca implements Descuento {



       @Override
    public double aplicar(double valor) {

        System.out.println("APLICANDO SOLCA");
        double valorADescontar = valor * 0.15;

        return valor - valorADescontar;
    }

}
