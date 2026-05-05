package uce.edu.pa2.api.bodega;

import java.time.DayOfWeek;
import java.time.LocalDate;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoPorFindeSemana implements Descuento {

    @Override
    public double aplicar(double valor) {

        DayOfWeek diaActual = LocalDate.now().getDayOfWeek();

        if (diaActual == DayOfWeek.FRIDAY ||
                diaActual == DayOfWeek.SATURDAY ||
                diaActual == DayOfWeek.SUNDAY) {
            System.out.println("Aplicando descuento por fin de semana");
            return valor - 0.05;

        } else {
            System.out.println("Descuento por fin de semana no aplica");
            return valor;
        }
    }

}
