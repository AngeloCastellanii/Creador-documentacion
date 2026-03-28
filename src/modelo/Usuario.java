package modelo;

import anotaciones.DocAtributo;
import anotaciones.DocClase;
import anotaciones.DocMetodo;

@DocClase(
    nombre = "Usuario",
    descripcion = "Representa un usuario del sistema con datos basicos y estado de actividad.",
    autor = "Esteban Ceballos",
    version = "1.0",
    esSubclase = false
)
public class Usuario {

    @DocAtributo(
        tipo = "String",
        descripcion = "Nombre completo del usuario.",
        modificadores = {"private"}
    )
    private String nombre;

    @DocAtributo(
        tipo = "String",
        descripcion = "Correo electronico unico del usuario.",
        modificadores = {"private"}
    )
    private String correo;

    @DocAtributo(
        tipo = "boolean",
        descripcion = "Indica si el usuario esta activo.",
        modificadores = {"private"}
    )
    private boolean activo;

    @DocMetodo(
        descripcion = "Construye un usuario con nombre y correo.",
        parametros = {"String nombre", "String correo"},
        modificadores = {"public"},
        esConstructor = true
    )
    public Usuario(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
        this.activo = true;
    }

    @DocMetodo(
        descripcion = "Obtiene el nombre del usuario.",
        tipoRetorno = "String",
        modificadores = {"public"},
        esGetterOSetter = true
    )
    public String getNombre() {
        return nombre;
    }

    @DocMetodo(
        descripcion = "Actualiza el nombre del usuario.",
        parametros = {"String nombre"},
        tipoRetorno = "void",
        modificadores = {"public"},
        esGetterOSetter = true
    )
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @DocMetodo(
        descripcion = "Obtiene el estado de actividad del usuario.",
        tipoRetorno = "boolean",
        modificadores = {"public"},
        esGetterOSetter = true
    )
    public boolean isActivo() {
        return activo;
    }

    @DocMetodo(
        descripcion = "Desactiva al usuario en el sistema.",
        tipoRetorno = "void",
        modificadores = {"public"}
    )
    public void desactivar() {
        this.activo = false;
    }

    @DocMetodo(
        descripcion = "Devuelve una representacion textual del usuario.",
        tipoRetorno = "String",
        modificadores = {"public"},
        esSobreescrito = true
    )
    @Override
    public String toString() {
        return "Usuario{" +
            "nombre='" + nombre + '\'' +
            ", correo='" + correo + '\'' +
            ", activo=" + activo +
            '}';
    }
}
