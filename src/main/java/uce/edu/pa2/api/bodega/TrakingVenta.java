package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

@Dependent
public class TrakingVenta {

    private long tiempoInicio = 0;
    private long tiempoFinal = 0;
    private long tiempoTotalAcumulado = 0;
    private int numeroOperaciones = 0;

    public void iniciar() {
        this.tiempoInicio = System.currentTimeMillis();

    }

    public void finalizar() {

        long tiempoFin = System.currentTimeMillis();
        long tiempoEjecucion = tiempoFin - this.tiempoInicio;
        System.out.println("Duracion de la venta: " + tiempoEjecucion);
        this.tiempoTotalAcumulado += tiempoEjecucion;
        this.numeroOperaciones++;

        System.out.println("Duracion de la venta: " + tiempoEjecucion);
        System.out.println("Tiempo Acumulado: " + this.tiempoTotalAcumulado);
        System.out.println("# operaciones: " + this.numeroOperaciones);

    }
}
