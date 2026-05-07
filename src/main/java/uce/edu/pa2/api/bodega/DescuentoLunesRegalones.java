package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class DescuentoLunesRegalones implements Descuento {


      @Override
    public double aplicar(double valor) {

        System.out.println("APLICANDO Descuento LunesRegalones");
        double valorADescontar = valor * 0.10;

        return valor - valorADescontar;
    }
}
