package anotaciones;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
public @interface DocMetodo {
    String descripcion();

    String[] parametros() default {};

    String tipoRetorno() default "void";

    String[] modificadores() default {"public"};

    boolean esGetterOSetter() default false;

    boolean esConstructor() default false;

    boolean esSobreescrito() default false;
}
