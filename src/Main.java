/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    // Tabla Hash
    static HashMap<String, String> tablaHash = new HashMap<>();

    public static void analizarCodigo(String codigo) {

        String[] lineas = codigo.split("\n");

        // Expresión regular para tokens
        String patron = "[a-zA-Z_][a-zA-Z0-9_]*|\\d+\\.\\d+|\\d+|[=+\\-*/;,()]";

        Pattern pattern = Pattern.compile(patron);

        for (int fila = 0; fila < lineas.length; fila++) {

            Matcher matcher = pattern.matcher(lineas[fila]);

            while (matcher.find()) {

                String token = matcher.group();

                int columna = matcher.start();

                String clave = fila + "," + columna;

                // Insertar en tabla hash
                tablaHash.put(clave, token);
            }
        }
    }

    public static void mostrarTabla() {

        System.out.println("\nTABLA HASH");
        System.out.println("---------------------------");
        System.out.println("Clave Hash\tToken");
        System.out.println("---------------------------");

        for (Map.Entry<String, String> entry : tablaHash.entrySet()) {

            System.out.println(entry.getKey() + "\t\t" + entry.getValue());
        }
    }

    public static void buscarToken() {

        Scanner sc = new Scanner(System.in);

        System.out.print("\nIngrese la clave a buscar (fila,columna): ");

        String clave = sc.nextLine();

        if (tablaHash.containsKey(clave)) {

            System.out.println("Token encontrado: " + tablaHash.get(clave));

        } else {

            System.out.println("No existe token con esa clave.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StringBuilder codigo = new StringBuilder();

        System.out.println("Ingrese código.");
        System.out.println("Escriba FIN para terminar:\n");

        while (true) {

            String linea = sc.nextLine();

            if (linea.equalsIgnoreCase("FIN")) {
                break;
            }

            codigo.append(linea).append("\n");
        }

        analizarCodigo(codigo.toString());

        mostrarTabla();

        buscarToken();
    }
}