# Documentacion Tecnica: CuentaBancaria

## Resumen de Clase

- **Nombre de Clase:** modelo.CuentaBancaria
- **Descripcion:** Representa una cuenta bancaria simple con operaciones de deposito y retiro.
- **Autor:** Angelo Castellani
- **Version:** 1.0
- **Es Subclase:** No

## Indice

| Clase | Atributos | Constructores | Metodos |
|---|---|---|---|
| [Resumen](#resumen-de-clase) | [Atributos](#atributos) | [Constructores](#constructores) | [Metodos](#metodos) |

## Atributos

| Nombre | Tipo | Modificadores | Descripcion |
|---|---|---|---|
| titular | String | private | Nombre completo del titular de la cuenta. |
| numeroCuenta | String | private, final | Identificador unico de la cuenta. |
| saldo | double | private | Saldo disponible en la cuenta. |

## Constructores

### modelo.CuentaBancaria

- **Descripcion:** Crea una nueva cuenta con un saldo inicial.
- **Parametros:** String titular, String numeroCuenta, double saldoInicial
- **Tipo de Retorno:** void
- **Modificadores:** public
- **Es Constructor:** Si

```java
public modelo.CuentaBancaria(java.lang.String,java.lang.String,double)
```

## Metodos

### toString

- **Descripcion:** Devuelve una representacion textual de la cuenta.
- **Parametros:** (vacio)
- **Tipo de Retorno:** String
- **Modificadores:** public
- **Es Getter/Setter:** No
- **Es Constructor:** No
- **Es Sobreescrito:** Si

```java
public java.lang.String modelo.CuentaBancaria.toString()
```

### getSaldo

- **Descripcion:** Obtiene el saldo actual de la cuenta.
- **Parametros:** (vacio)
- **Tipo de Retorno:** double
- **Modificadores:** public
- **Es Getter/Setter:** Si
- **Es Constructor:** No
- **Es Sobreescrito:** No

```java
public double modelo.CuentaBancaria.getSaldo()
```

### retirar

- **Descripcion:** Descuenta un monto del saldo si hay fondos suficientes.
- **Parametros:** double monto
- **Tipo de Retorno:** void
- **Modificadores:** public
- **Es Getter/Setter:** No
- **Es Constructor:** No
- **Es Sobreescrito:** No

```java
public void modelo.CuentaBancaria.retirar(double)
```

### depositar

- **Descripcion:** Aumenta el saldo de la cuenta con el monto indicado.
- **Parametros:** double monto
- **Tipo de Retorno:** void
- **Modificadores:** public
- **Es Getter/Setter:** No
- **Es Constructor:** No
- **Es Sobreescrito:** No

```java
public void modelo.CuentaBancaria.depositar(double)
```

### setTitular

- **Descripcion:** Actualiza el nombre del titular de la cuenta.
- **Parametros:** String titular
- **Tipo de Retorno:** void
- **Modificadores:** public
- **Es Getter/Setter:** Si
- **Es Constructor:** No
- **Es Sobreescrito:** No

```java
public void modelo.CuentaBancaria.setTitular(java.lang.String)
```

