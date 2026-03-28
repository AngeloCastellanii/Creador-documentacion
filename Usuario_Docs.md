# Documentacion Tecnica: Usuario

## Resumen de Clase

- **Nombre de Clase:** modelo.Usuario
- **Descripcion:** Representa un usuario del sistema con datos basicos y estado de actividad.
- **Autor:** Esteban Ceballos
- **Version:** 1.0
- **Es Subclase:** No

## Indice

| Clase | Atributos | Constructores | Metodos |
|---|---|---|---|
| [Resumen](#resumen-de-clase) | [Atributos](#atributos) | [Constructores](#constructores) | [Metodos](#metodos) |

## Atributos

| Nombre | Tipo | Modificadores | Descripcion |
|---|---|---|---|
| nombre | String | private | Nombre completo del usuario. |
| correo | String | private | Correo electronico unico del usuario. |
| activo | boolean | private | Indica si el usuario esta activo. |

## Constructores

### modelo.Usuario

- **Descripcion:** Construye un usuario con nombre y correo.
- **Parametros:** String nombre, String correo
- **Tipo de Retorno:** void
- **Modificadores:** public
- **Es Constructor:** Si

```java
public modelo.Usuario(java.lang.String,java.lang.String)
```

## Metodos

### toString

- **Descripcion:** Devuelve una representacion textual del usuario.
- **Parametros:** (vacio)
- **Tipo de Retorno:** String
- **Modificadores:** public
- **Es Getter/Setter:** No
- **Es Constructor:** No
- **Es Sobreescrito:** Si

```java
public java.lang.String modelo.Usuario.toString()
```

### setNombre

- **Descripcion:** Actualiza el nombre del usuario.
- **Parametros:** String nombre
- **Tipo de Retorno:** void
- **Modificadores:** public
- **Es Getter/Setter:** Si
- **Es Constructor:** No
- **Es Sobreescrito:** No

```java
public void modelo.Usuario.setNombre(java.lang.String)
```

### getNombre

- **Descripcion:** Obtiene el nombre del usuario.
- **Parametros:** (vacio)
- **Tipo de Retorno:** String
- **Modificadores:** public
- **Es Getter/Setter:** Si
- **Es Constructor:** No
- **Es Sobreescrito:** No

```java
public java.lang.String modelo.Usuario.getNombre()
```

### desactivar

- **Descripcion:** Desactiva al usuario en el sistema.
- **Parametros:** (vacio)
- **Tipo de Retorno:** void
- **Modificadores:** public
- **Es Getter/Setter:** No
- **Es Constructor:** No
- **Es Sobreescrito:** No

```java
public void modelo.Usuario.desactivar()
```

### isActivo

- **Descripcion:** Obtiene el estado de actividad del usuario.
- **Parametros:** (vacio)
- **Tipo de Retorno:** boolean
- **Modificadores:** public
- **Es Getter/Setter:** Si
- **Es Constructor:** No
- **Es Sobreescrito:** No

```java
public boolean modelo.Usuario.isActivo()
```

