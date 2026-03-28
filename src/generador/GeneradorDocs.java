package generador;

import anotaciones.DocAtributo;
import anotaciones.DocClase;
import anotaciones.DocMetodo;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GeneradorDocs {

    public static void main(String[] args) {
        String nombreClase = args.length > 0 ? args[0] : "modelo.CuentaBancaria";

        try {
            DocumentacionClase datos = analizarClase(nombreClase);
            Path salida = MarkdownWriter.escribirArchivo(datos, Path.of("."));
            System.out.println("Documentacion generada en: " + salida.toAbsolutePath());
        } catch (ClassNotFoundException e) {
            System.err.println("No se encontro la clase: " + nombreClase);
        } catch (IOException e) {
            System.err.println("Error de escritura al generar el archivo Markdown: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Error de validacion: " + e.getMessage());
        }
    }

    public static DocumentacionClase analizarClase(String nombreClase) throws ClassNotFoundException {
        Class<?> clase = Class.forName(nombreClase);

        if (!clase.isAnnotationPresent(DocClase.class)) {
            throw new IllegalArgumentException(
                "La clase " + nombreClase + " no tiene la anotacion @DocClase."
            );
        }

        DocClase metaClase = clase.getAnnotation(DocClase.class);
        DocumentacionClase documentacion = new DocumentacionClase(
            clase.getSimpleName(),
            clase.getName(),
            metaClase.nombre(),
            metaClase.descripcion(),
            metaClase.autor(),
            metaClase.version(),
            metaClase.esSubclase()
        );

        for (Field field : clase.getDeclaredFields()) {
            if (!field.isAnnotationPresent(DocAtributo.class)) {
                continue;
            }
            DocAtributo metaAtributo = field.getAnnotation(DocAtributo.class);
            documentacion.atributos.add(
                new AtributoDoc(
                    field.getName(),
                    metaAtributo.tipo(),
                    metaAtributo.descripcion(),
                    metaAtributo.modificadores()
                )
            );
        }

        for (Constructor<?> constructor : clase.getDeclaredConstructors()) {
            if (!constructor.isAnnotationPresent(DocMetodo.class)) {
                continue;
            }
            DocMetodo metaMetodo = constructor.getAnnotation(DocMetodo.class);
            documentacion.constructores.add(
                new MetodoDoc(
                    constructor.getName(),
                    constructor.toGenericString(),
                    metaMetodo.descripcion(),
                    metaMetodo.parametros(),
                    metaMetodo.tipoRetorno(),
                    metaMetodo.modificadores(),
                    metaMetodo.esGetterOSetter(),
                    true,
                    metaMetodo.esSobreescrito()
                )
            );
        }

        for (Method method : clase.getDeclaredMethods()) {
            if (!method.isAnnotationPresent(DocMetodo.class)) {
                continue;
            }
            DocMetodo metaMetodo = method.getAnnotation(DocMetodo.class);
            documentacion.metodos.add(
                new MetodoDoc(
                    method.getName(),
                    method.toGenericString(),
                    metaMetodo.descripcion(),
                    metaMetodo.parametros(),
                    metaMetodo.tipoRetorno(),
                    metaMetodo.modificadores(),
                    metaMetodo.esGetterOSetter(),
                    metaMetodo.esConstructor(),
                    metaMetodo.esSobreescrito()
                )
            );
        }

        return documentacion;
    }

    public static class DocumentacionClase {
        public final String nombreSimple;
        public final String nombreCompleto;
        public final String nombreDocumento;
        public final String descripcion;
        public final String autor;
        public final String version;
        public final boolean esSubclase;
        public final List<AtributoDoc> atributos;
        public final List<MetodoDoc> constructores;
        public final List<MetodoDoc> metodos;

        public DocumentacionClase(
            String nombreSimple,
            String nombreCompleto,
            String nombreDocumento,
            String descripcion,
            String autor,
            String version,
            boolean esSubclase
        ) {
            this.nombreSimple = nombreSimple;
            this.nombreCompleto = nombreCompleto;
            this.nombreDocumento = nombreDocumento;
            this.descripcion = descripcion;
            this.autor = autor;
            this.version = version;
            this.esSubclase = esSubclase;
            this.atributos = new ArrayList<>();
            this.constructores = new ArrayList<>();
            this.metodos = new ArrayList<>();
        }
    }

    public static class AtributoDoc {
        public final String nombre;
        public final String tipo;
        public final String descripcion;
        public final String[] modificadores;

        public AtributoDoc(String nombre, String tipo, String descripcion, String[] modificadores) {
            this.nombre = nombre;
            this.tipo = tipo;
            this.descripcion = descripcion;
            this.modificadores = modificadores;
        }
    }

    public static class MetodoDoc {
        public final String nombre;
        public final String firma;
        public final String descripcion;
        public final String[] parametros;
        public final String tipoRetorno;
        public final String[] modificadores;
        public final boolean esGetterOSetter;
        public final boolean esConstructor;
        public final boolean esSobreescrito;

        public MetodoDoc(
            String nombre,
            String firma,
            String descripcion,
            String[] parametros,
            String tipoRetorno,
            String[] modificadores,
            boolean esGetterOSetter,
            boolean esConstructor,
            boolean esSobreescrito
        ) {
            this.nombre = nombre;
            this.firma = firma;
            this.descripcion = descripcion;
            this.parametros = parametros;
            this.tipoRetorno = tipoRetorno;
            this.modificadores = modificadores;
            this.esGetterOSetter = esGetterOSetter;
            this.esConstructor = esConstructor;
            this.esSobreescrito = esSobreescrito;
        }
    }
}
