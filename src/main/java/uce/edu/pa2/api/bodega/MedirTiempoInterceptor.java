package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(2)
public class MedirTiempoInterceptor {

    @AroundInvoke // le dice al metodo que se va a ejecutar
                  // alrededor de la ejecucion de un metodo

    public Object medir(InvocationContext context) throws Exception {

        System.out.println("se ejecuto antes del tiempo");
        System.out.println("METODO INTERECEPTADO: " + context.getMethod().getName());

        long inicio = System.currentTimeMillis();

        // inicia la ejecucion del metodo
        // si no se llama al proceed nunca se ejecuta el metodo
        Object resultado = context.proceed();
        // pasa a la linea 21 una vez que se ternime de ejecutar el metodo de negocio

        long fin = System.currentTimeMillis();

        long tiempoTranscurrido = fin - inicio;

        System.out.println("tienpo transcurrido: " + tiempoTranscurrido);

        return resultado;
    }

}
