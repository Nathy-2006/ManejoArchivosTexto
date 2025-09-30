/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package manejoarchivostexto;

/**
 *
 * @author NATHALIA BARREIRO
 */
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class ManejoArchivosTexto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Nombre del archivo donde se escribirán y leerán las notas
        String nombreArchivo = "mis_notas.txt";

        // Escritura de archivo de texto
        escribirArchivo(nombreArchivo);

        // Lectura de archivo de texto
        leerArchivo(nombreArchivo);
    }

    /**
     * Método que escribe varias notas en un archivo de texto.
     * Utiliza FileWriter y PrintWriter.
     * @param nombreArchivo
     */
    public static void escribirArchivo(String nombreArchivo) {
        try {
            // FileWriter se encarga de abrir/crear el archivo
            FileWriter archivo = new FileWriter(nombreArchivo);

            // Escribimos al menos tres líneas de notas personales
            try ( // PrintWriter facilita la escritura de texto en el archivo
                    PrintWriter pw = new PrintWriter(archivo)) {
                // Escribimos al menos tres líneas de notas personales
                pw.println("Hoy aprendí a manejar archivos en Java.");
                pw.println("Es importante cerrar los recursos después de usarlos.");
                pw.println("Practicar con ejemplos me ayuda a reforzar el aprendizaje.");
                // Cerramos el PrintWriter (esto también cierra el FileWriter)
            }

            System.out.println("Archivo escrito correctamente.\n");
        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir el archivo: " + e.getMessage());
        }
    }

    /**
     * Método que lee el contenido de un archivo de texto línea por línea.
     * Utiliza FileReader y BufferedReader.
     * @param nombreArchivo
     */
    
    public static void leerArchivo(String nombreArchivo) {
        try {
            // FileReader abre el archivo para lectura
            FileReader archivo = new FileReader(nombreArchivo);

            try ( // BufferedReader permite leer el archivo línea por línea
                    BufferedReader br = new BufferedReader(archivo)) {
                String linea;
                // Leemos cada línea hasta que sea null (fin del archivo)
                while ((linea = br.readLine()) != null) {
                    System.out.println("Nota: " + linea);
                }
                // Cerramos el BufferedReader (esto también cierra el FileReader)
            }

        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo: " + e.getMessage());
        }
    }
    
}
