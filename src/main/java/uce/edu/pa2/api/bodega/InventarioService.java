package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

public class InventarioService {


@MedirTiempo
    public void registrarInventario(Venta venta) {
        
       
        
        System.out.println("Registrando Inventario");
       try {
        Thread.sleep(500);
       } catch (Exception e) {
        
       }
       

    }}
