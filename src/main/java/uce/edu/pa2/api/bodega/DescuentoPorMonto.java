package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

public class DescuentoPorMonto implements Descuento {

    @Override
    public double aplicar(double valor) {

        if (valor > 100) {

            System.out.println("Aplicando Descuento por superar los 100$");
            return valor - 0.20;

        } else
            System.out.println("Descuento por monto no alcanzado");
        return valor;
    }

}
