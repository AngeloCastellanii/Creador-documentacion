package generador;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.stream.Collectors;

public class MarkdownWriter {

    private MarkdownWriter() {
    }

    public static Path escribirArchivo(GeneradorDocs.DocumentacionClase doc, Path directorio) throws IOException {
        String nombreArchivo = doc.nombreSimple + "_Docs.md";
        Path salida = directorio.resolve(nombreArchivo).normalize();
        Files.writeString(salida, construirMarkdown(doc), StandardCharsets.UTF_8);
        return salida;
    }

    public static String construirMarkdown(GeneradorDocs.DocumentacionClase doc) {
        StringBuilder sb = new StringBuilder();

        sb.append("# Documentacion Tecnica: ").append(doc.nombreDocumento).append("\n\n");
        sb.append("## Resumen de Clase\n\n");
        sb.append("- **Nombre de Clase:** ").append(doc.nombreCompleto).append("\n");
        sb.append("- **Descripcion:** ").append(doc.descripcion).append("\n");
        sb.append("- **Autor:** ").append(doc.autor).append("\n");
        sb.append("- **Version:** ").append(doc.version).append("\n");
        sb.append("- **Es Subclase:** ").append(doc.esSubclase ? "Si" : "No").append("\n\n");

        sb.append("## Indice\n\n");
        sb.append("| Clase | Atributos | Constructores | Metodos |\n");
        sb.append("|---|---|---|---|\n");
        sb.append("| [Resumen](#resumen-de-clase) | [Atributos](#atributos) | [Constructores](#constructores) | [Metodos](#metodos) |\n\n");

        sb.append("## Atributos\n\n");
        if (doc.atributos.isEmpty()) {
            sb.append("No hay atributos anotados con @DocAtributo.\n\n");
        } else {
            sb.append("| Nombre | Tipo | Modificadores | Descripcion |\n");
            sb.append("|---|---|---|---|\n");
            for (GeneradorDocs.AtributoDoc atributo : doc.atributos) {
                sb.append("| ").append(atributo.nombre)
                    .append(" | ").append(atributo.tipo)
                    .append(" | ").append(join(atributo.modificadores))
                    .append(" | ").append(escapePipes(atributo.descripcion))
                    .append(" |\n");
            }
            sb.append("\n");
        }

        sb.append("## Constructores\n\n");
        if (doc.constructores.isEmpty()) {
            sb.append("No hay constructores anotados con @DocMetodo.\n\n");
        } else {
            for (GeneradorDocs.MetodoDoc constructor : doc.constructores) {
                sb.append("### ").append(constructor.nombre).append("\n\n");
                sb.append("- **Descripcion:** ").append(constructor.descripcion).append("\n");
                sb.append("- **Parametros:** ").append(join(constructor.parametros)).append("\n");
                sb.append("- **Tipo de Retorno:** ").append(constructor.tipoRetorno).append("\n");
                sb.append("- **Modificadores:** ").append(join(constructor.modificadores)).append("\n");
                sb.append("- **Es Constructor:** ").append(constructor.esConstructor ? "Si" : "No").append("\n");
                sb.append("\n```java\n").append(constructor.firma).append("\n```\n\n");
            }
        }

        sb.append("## Metodos\n\n");
        if (doc.metodos.isEmpty()) {
            sb.append("No hay metodos anotados con @DocMetodo.\n");
        } else {
            for (GeneradorDocs.MetodoDoc metodo : doc.metodos) {
                sb.append("### ").append(metodo.nombre).append("\n\n");
                sb.append("- **Descripcion:** ").append(metodo.descripcion).append("\n");
                sb.append("- **Parametros:** ").append(join(metodo.parametros)).append("\n");
                sb.append("- **Tipo de Retorno:** ").append(metodo.tipoRetorno).append("\n");
                sb.append("- **Modificadores:** ").append(join(metodo.modificadores)).append("\n");
                sb.append("- **Es Getter/Setter:** ").append(metodo.esGetterOSetter ? "Si" : "No").append("\n");
                sb.append("- **Es Constructor:** ").append(metodo.esConstructor ? "Si" : "No").append("\n");
                sb.append("- **Es Sobreescrito:** ").append(metodo.esSobreescrito ? "Si" : "No").append("\n");
                sb.append("\n```java\n").append(metodo.firma).append("\n```\n\n");
            }
        }

        return sb.toString();
    }

    private static String join(String[] values) {
        if (values == null || values.length == 0) {
            return "(vacio)";
        }
        return Arrays.stream(values).collect(Collectors.joining(", "));
    }

    private static String escapePipes(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", "\\|");
    }
}
