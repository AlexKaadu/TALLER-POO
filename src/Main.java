
import javax.swing.*;

import GUI.VentanaPrincipal;
import Logica.SistemaF1;
import Logica.GestorArchivos;

/**
 * Clase Main - Punto de entrada del sistema
 * Carga los datos desde CSV e inicia la interfaz gráfica
 */
public class Main {

    public static void main(String[] args) {
    
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            
        }

        // Mensaje de bienvenida
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN F1           ║");
        System.out.println("╚════════════════════════════════════╝");

        // 1. Crear el sistema
        SistemaF1 sistema = new SistemaF1();

        // 2. Crear el gestor de archivos
        GestorArchivos gestor = new GestorArchivos(sistema);

        // 3. Cargar datos desde CSV
        boolean cargado = gestor.cargarTodosDatos();

        if (!cargado) {
            System.err.println("\nNo se pudieron cargar los archivos CSV");
            System.err.println("   El sistema continuará sin datos precargados\n");

            int opcion = JOptionPane.showConfirmDialog(
                    null,
                    "No se pudieron cargar los archivos CSV.\n" +
                            "¿Desea continuar sin datos precargados?",
                    "Advertencia",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (opcion != JOptionPane.YES_OPTION) {
                System.out.println("Aplicación cancelada por el usuario");
                System.exit(0);
            }
        }

        // 4. Iniciar la interfaz gráfica
        SwingUtilities.invokeLater(() -> {
            try {
                new VentanaPrincipal(sistema, gestor);
                System.out.println("Interfaz gráfica iniciada correctamente\n");
            } catch (Exception e) {
                System.err.println("Error al iniciar la interfaz gráfica:");
                e.printStackTrace();
                JOptionPane.showMessageDialog(
                        null,
                        "Error al iniciar la aplicación:\n" + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}