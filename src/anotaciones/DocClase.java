package anotaciones;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface DocClase {
    String nombre();

    String descripcion();

    String autor() default "Angelo Castellani";

    String version() default "1.0";

    boolean esSubclase() default false;
}
