package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import GUI.helper_classes.*;
import Logica.SistemaF1;
import Logica.GestorArchivos;
import Logica.PilotoRanking;
import Logica.AutoCarreras;
import Base.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * Ventana principal del sistema de gestión F1.
 * Proporciona el menú principal con acceso a todas las funcionalidades:
 * registro de datos, consulta de ranking y generación de informes.
 * 
 * @author Tu Nombre
 * @version 1.0
 */
public class VentanaPrincipal extends JFrame {
    /** Botón para registrar piloto */
    private JButton btnRegistrarPilotoCompleto;
    /** Botón para registrar mecánico */
    private JButton btnRegistrarMecanico;
    // Colores para los botones del menú principal
    private JButton[] botonesMenu;

    /**
     * Panel personalizado que permite mostrar una imagen de fondo.
     */
    private class BackgroundPanel extends JPanel {
        /** Imagen de fondo */
        private Image backgroundImage;

        /**
         * Crea un panel con imagen de fondo.
         * 
         * @param imagePath Ruta de la imagen
         */
        public BackgroundPanel(String imagePath) {
            try {
                backgroundImage = new ImageIcon(imagePath).getImage();
            } catch (Exception e) {
                backgroundImage = null;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    /** Sistema de gestión F1 */
    private SistemaF1 sistema;

    /** Gestor de archivos CSV */
    private GestorArchivos gestor;

    /** Panel principal */
    private JPanel panel;

    /** Botón para registrar carreras */
    private JButton btnRegistrarCarrera;

    /** Botón para ver ranking de pilotos */
    private JButton btnVerRanking;

    /** Botón para generar informes */
    private JButton btnGenerarInformes;

    /** Botón para salir del sistema */
    private JButton btnSalir;

    /** Botón para registrar resultados */
    private JButton btnRegistrarResultados;

    /**
     * Crea la ventana principal del sistema.
     * 
     * @param sistema Sistema F1 con los datos cargados
     * @param gestor  Gestor de archivos para persistencia
     */
    public VentanaPrincipal(SistemaF1 sistema, GestorArchivos gestor) {
        this.sistema = sistema;
        this.gestor = gestor;

        configurarCierreVentana();
        initComponents();
        conectarEventos();
        setVisible(true);
    }

    /**
     * Configura el comportamiento al cerrar la ventana.
     * Pregunta al usuario si desea guardar los cambios.
     */
    private void configurarCierreVentana() {
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int opcion = JOptionPane.showConfirmDialog(
                        VentanaPrincipal.this,
                        "¿Guardar cambios antes de salir?",
                        "Confirmar salida",
                        JOptionPane.YES_NO_CANCEL_OPTION);

                if (opcion == JOptionPane.YES_OPTION) {
                    if (gestor.guardarTodosDatos()) {
                        System.out.println("Datos guardados. ¡Hasta luego!");
                        System.exit(0);
                    } else {
                        JOptionPane.showMessageDialog(
                                VentanaPrincipal.this,
                                "Error al guardar los datos",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } else if (opcion == JOptionPane.NO_OPTION) {
                    System.out.println("Saliendo sin guardar...");
                    System.exit(0);
                }
            }
        });
    }

    /**
     * Inicializa todos los componentes visuales de la ventana.
     */
    private void initComponents() {
        setTitle("Sistema de Gestión F1");
        setSize(900, 500);
        setLocationRelativeTo(null);

        panel = new BackgroundPanel("imagen/F1.jpg");
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        JPanel centrarPanel = new JPanel();
        centrarPanel.setOpaque(false);
        centrarPanel.setLayout(new BoxLayout(centrarPanel, BoxLayout.Y_AXIS));

        centrarPanel.add(Box.createVerticalStrut(50));

        // Inicialización de todos los botones del menú principal
        btnRegistrarPilotoCompleto = new JButton("Registrar piloto");
        btnRegistrarMecanico = new JButton("Registrar mecánico");
        btnRegistrarCarrera = new JButton("Registrar carrera");
        btnRegistrarResultados = new JButton("Resultados");
        btnVerRanking = new JButton("Ver ranking");
        btnGenerarInformes = new JButton("Generar informes");
        btnSalir = new JButton("Salir");

        Dimension botonAlargado = new Dimension(220, 55);
        JButton[] todosLosBotones = {
                btnRegistrarPilotoCompleto, btnRegistrarMecanico, btnRegistrarCarrera,
                btnRegistrarResultados, btnVerRanking, btnGenerarInformes, btnSalir
        };
        for (JButton boton : todosLosBotones) {
            boton.setMaximumSize(botonAlargado);
            boton.setPreferredSize(botonAlargado);
            boton.setMinimumSize(botonAlargado);
            boton.setAlignmentX(Component.CENTER_ALIGNMENT);
            boton.setFont(CustomFontLoader.loadFont("./resources/fonts/Lexend.ttf", 20));
            boton.setBorder(new RoundedBorder(4, Color.decode("#3d364a"), 1));
            boton.setFocusPainted(false);
            boton.setForeground(Color.decode("#000"));
        }

        // Colores iniciales y específicos
        Color verdeMenu = Color.decode("#4CAF50");
        btnRegistrarPilotoCompleto.setBackground(verdeMenu);
        btnRegistrarMecanico.setBackground(verdeMenu);
        btnRegistrarCarrera.setBackground(verdeMenu);
        btnRegistrarResultados.setBackground(verdeMenu);
        btnVerRanking.setBackground(verdeMenu);
        btnGenerarInformes.setBackground(verdeMenu);
        btnSalir.setBackground(verdeMenu);

        // No listeners de color: todos los botones son verdes siempre

        // Listeners de acción
        btnRegistrarPilotoCompleto.addActionListener(e -> mostrarDialogoRegistrarPilotoCompleto());
        centrarPanel.add(btnRegistrarPilotoCompleto);
        centrarPanel.add(Box.createVerticalStrut(10));

        btnRegistrarMecanico.addActionListener(e -> mostrarDialogoRegistrarMecanico());
        centrarPanel.add(btnRegistrarMecanico);
        centrarPanel.add(Box.createVerticalStrut(10));

        centrarPanel.add(btnRegistrarCarrera);
        centrarPanel.add(Box.createVerticalStrut(10));
        centrarPanel.add(btnRegistrarResultados);
        centrarPanel.add(Box.createVerticalStrut(10));
        centrarPanel.add(btnVerRanking);
        centrarPanel.add(Box.createVerticalStrut(10));
        centrarPanel.add(btnGenerarInformes);
        centrarPanel.add(Box.createVerticalStrut(10));
        centrarPanel.add(btnSalir);
        centrarPanel.add(Box.createVerticalStrut(20));

        panel.add(Box.createVerticalGlue());
        panel.add(centrarPanel);
        panel.add(Box.createVerticalGlue());

        add(panel);

        // Inicializar arreglo de botones del menú principal
        botonesMenu = todosLosBotones;
        // Asegurar color verde al inicio
        for (JButton b : botonesMenu) {
            b.setBackground(verdeMenu);
        }
    }

    /**
     * Muestra el diálogo para registrar un piloto completo con su contrato.
     */
    private void mostrarDialogoRegistrarPilotoCompleto() {
        JDialog dialog = new JDialog(this, "Registrar Piloto Completo", true);
        dialog.setSize(400, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblDni = new JLabel("DNI:");
        JTextField txtDni = new JTextField();
        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField();
        JLabel lblApellido = new JLabel("Apellido:");
        JTextField txtApellido = new JTextField();
        JLabel lblNumero = new JLabel("N° Competencia:");
        JTextField txtNumero = new JTextField();

        JLabel lblPais = new JLabel("País:");
        JComboBox<Pais> cbPais = new JComboBox<>();
        for (Pais p : sistema.getPaises())
            cbPais.addItem(p);

        JLabel lblEscuderia = new JLabel("Escudería:");
        JComboBox<Escuderia> cbEscuderia = new JComboBox<>();
        for (Escuderia e : sistema.getEscuderias())
            cbEscuderia.addItem(e);

        JLabel lblDesde = new JLabel("Desde (yyyy/MM/dd):");
        JTextField txtDesde = new JTextField();
        JLabel lblHasta = new JLabel("Hasta (yyyy/MM/dd):");
        JTextField txtHasta = new JTextField();

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.addActionListener(e -> {
            try {
                String dni = txtDni.getText().trim();
                String nombre = txtNombre.getText().trim();
                String apellido = txtApellido.getText().trim();
                String numeroStr = txtNumero.getText().trim();
                Pais pais = (Pais) cbPais.getSelectedItem();
                Escuderia escuderia = (Escuderia) cbEscuderia.getSelectedItem();
                String desde = txtDesde.getText().trim();
                String hasta = txtHasta.getText().trim();

                if (dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || desde.isEmpty() || hasta.isEmpty()
                        || numeroStr.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Completa todos los campos.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validar formato de DNI para piloto: P y 3 dígitos
                if (!dni.matches("P\\d{3}")) {
                    JOptionPane.showMessageDialog(dialog,
                            "El DNI de piloto debe tener el formato 'P' seguido de 3 números (ej: P001)",
                            "Error de formato", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validar que el número de competencia sea numérico
                if (!numeroStr.matches("\\d+")) {
                    JOptionPane.showMessageDialog(dialog, "El número de competencia debe ser numérico.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int numero = Integer.parseInt(numeroStr);

                // Validar formato de fechas
                if (!desde.matches("\\d{4}/\\d{2}/\\d{2}")) {
                    JOptionPane.showMessageDialog(dialog, "El campo 'Desde' debe tener formato yyyy/MM/dd.",
                            "Error de formato", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!hasta.matches("\\d{4}/\\d{2}/\\d{2}")) {
                    JOptionPane.showMessageDialog(dialog, "El campo 'Hasta' debe tener formato yyyy/MM/dd.",
                            "Error de formato", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validar que el DNI no exista ya en la lista de pilotos
                boolean dniExiste = false;
                for (Piloto p : sistema.getPilotos()) {
                    if (p.getDni() != null && p.getDni().equals(dni)) {
                        dniExiste = true;
                        break;
                    }
                }
                if (dniExiste) {
                    JOptionPane.showMessageDialog(dialog, "El DNI ingresado ya existe para otro piloto.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                sistema.crearPilotoCompleto(dni, nombre, apellido, numero, pais, escuderia, desde, hasta, null, null,
                        null);
                // Guardar el contrato en el CSV
                gestor.guardarContratoIndividual(dni, escuderia != null ? escuderia.getNombre() : "", desde, hasta);

                JOptionPane.showMessageDialog(dialog, "Piloto registrado correctamente.", "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error al registrar piloto: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        int y = 0;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblDni, gbc);
        gbc.gridx = 1;
        dialog.add(txtDni, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblNombre, gbc);
        gbc.gridx = 1;
        dialog.add(txtNombre, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblApellido, gbc);
        gbc.gridx = 1;
        dialog.add(txtApellido, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblNumero, gbc);
        gbc.gridx = 1;
        dialog.add(txtNumero, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblPais, gbc);
        gbc.gridx = 1;
        dialog.add(cbPais, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblEscuderia, gbc);
        gbc.gridx = 1;
        dialog.add(cbEscuderia, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblDesde, gbc);
        gbc.gridx = 1;
        dialog.add(txtDesde, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblHasta, gbc);
        gbc.gridx = 1;
        dialog.add(txtHasta, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        dialog.add(btnRegistrar, gbc);

        dialog.setVisible(true);
    }

    /**
     * Muestra el diálogo para registrar un mecánico.
     */
    private void mostrarDialogoRegistrarMecanico() {
        JDialog dialog = new JDialog(this, "Registrar Mecánico", true);
        dialog.setSize(400, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblDni = new JLabel("DNI:");
        JTextField txtDni = new JTextField();
        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField();
        JLabel lblApellido = new JLabel("Apellido:");
        JTextField txtApellido = new JTextField();
        JLabel lblEspecialidad = new JLabel("Especialidad:");
        JComboBox<Especialidad> cbEspecialidad = new JComboBox<>(Especialidad.values());
        JLabel lblAnios = new JLabel("Años de experiencia:");
        JTextField txtAnios = new JTextField();
        JLabel lblPais = new JLabel("País:");
        JComboBox<Pais> cbPais = new JComboBox<>();
        for (Pais p : sistema.getPaises())
            cbPais.addItem(p);

        JLabel lblEscuderia = new JLabel("Escudería:");
        JComboBox<Escuderia> cbEscuderia = new JComboBox<>();
        for (Escuderia e : sistema.getEscuderias())
            cbEscuderia.addItem(e);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.addActionListener(e -> {
            try {
                String dni = txtDni.getText().trim();
                String nombre = txtNombre.getText().trim();
                String apellido = txtApellido.getText().trim();
                Especialidad especialidad = (Especialidad) cbEspecialidad.getSelectedItem();
                String aniosStr = txtAnios.getText().trim();
                Pais pais = (Pais) cbPais.getSelectedItem();
                Escuderia escuderia = (Escuderia) cbEscuderia.getSelectedItem();

                if (dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || aniosStr.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Completa todos los campos.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validar formato de DNI para mecánico: M y 3 dígitos
                if (!dni.matches("M\\d{3}")) {
                    JOptionPane.showMessageDialog(dialog,
                            "El DNI de mecánico debe tener el formato 'M' seguido de 3 números (ej: M001)",
                            "Error de formato", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validar que los años de experiencia sean numéricos
                if (!aniosStr.matches("\\d+")) {
                    JOptionPane.showMessageDialog(dialog, "Los años de experiencia deben ser numéricos.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int anios = Integer.parseInt(aniosStr);

                // Validar que el DNI no exista ya en la lista de mecánicos
                boolean dniExiste = false;
                for (Mecanico m : sistema.getMecanicos()) {
                    if (m.getDni() != null && m.getDni().equals(dni)) {
                        dniExiste = true;
                        break;
                    }
                }
                if (dniExiste) {
                    JOptionPane.showMessageDialog(dialog, "El DNI ingresado ya existe para otro mecánico.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Mecanico mecanico = new Mecanico(dni, nombre, apellido, especialidad, anios, pais);
                if (escuderia != null) {
                    mecanico.agregarEscuderia(escuderia);
                    escuderia.agregarMecanico(mecanico);
                }
                sistema.RegistrarMecanico(mecanico);

                JOptionPane.showMessageDialog(dialog, "Mecánico registrado correctamente.", "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error al registrar mecánico: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        int y = 0;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblDni, gbc);
        gbc.gridx = 1;
        dialog.add(txtDni, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblNombre, gbc);
        gbc.gridx = 1;
        dialog.add(txtNombre, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblApellido, gbc);
        gbc.gridx = 1;
        dialog.add(txtApellido, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblEspecialidad, gbc);
        gbc.gridx = 1;
        dialog.add(cbEspecialidad, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblAnios, gbc);
        gbc.gridx = 1;
        dialog.add(txtAnios, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblPais, gbc);
        gbc.gridx = 1;
        dialog.add(cbPais, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        dialog.add(lblEscuderia, gbc);
        gbc.gridx = 1;
        dialog.add(cbEscuderia, gbc);
        y++;
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        dialog.add(btnRegistrar, gbc);

        dialog.setVisible(true);
    }

    /**
     * Conecta los eventos de los botones con sus acciones correspondientes.
     */
    private void conectarEventos() {
        btnRegistrarCarrera.addActionListener(e -> {
            seleccionarBotonMenu(btnRegistrarCarrera);
            mostrarRegistroCarrera();
        });
        btnRegistrarResultados.addActionListener(e -> {
            seleccionarBotonMenu(btnRegistrarResultados);
            mostrarDialogoRegistrarResultadosCarrera();
        });
        btnVerRanking.addActionListener(e -> {
            seleccionarBotonMenu(btnVerRanking);
            mostrarRanking();
        });
        btnGenerarInformes.addActionListener(e -> {
            seleccionarBotonMenu(btnGenerarInformes);
            mostrarMenuInformes();
        });
        btnSalir.addActionListener(e -> {
            seleccionarBotonMenu(btnSalir);
            dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
        });
    }

    /**
     * Cambia el color del botón seleccionado a verde y los demás a violeta.
     */
    private void seleccionarBotonMenu(JButton botonSeleccionado) {
        // Todos los botones permanecen verdes siempre
        // No se cambia el color al seleccionar
        for (JButton b : botonesMenu) {
            b.setBackground(Color.decode("#4CAF50"));
        }
    }

    /**
     * Muestra el diálogo para registrar resultados de una carrera.
     */
    private void mostrarDialogoRegistrarResultadosCarrera() {
        JDialog dialogo = new JDialog(this, "Registrar Resultados de Carrera", true);
        dialogo.setSize(700, 500);
        dialogo.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelCarrera = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<Carrera> cbCarrera = new JComboBox<>();
        for (Carrera c : sistema.getCarreras()) {
            boolean tieneResultados = false;
            for (AutoPiloto ap : c.getAutoPilotos()) {
                if (ap.getPosicion() > 0) {
                    tieneResultados = true;
                    break;
                }
            }
            if (!tieneResultados) {
                cbCarrera.addItem(c);
            }
        }
        panelCarrera.add(new JLabel("Carrera:"));
        panelCarrera.add(cbCarrera);

        String[] columnas = { "Piloto", "Posición", "Vuelta Rápida" };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col > 0;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 2)
                    return Boolean.class;
                if (columnIndex == 1)
                    return Integer.class;
                return String.class;
            }
        };
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        cbCarrera.addActionListener(e -> {
            modelo.setRowCount(0);
            Carrera carrera = (Carrera) cbCarrera.getSelectedItem();
            if (carrera != null) {
                for (AutoPiloto ap : carrera.getAutoPilotos()) {
                    Piloto p = ap.getPiloto();
                    modelo.addRow(new Object[] { p.getNombreCompleto(), null, false });
                }
            }
        });

        if (cbCarrera.getItemCount() > 0) {
            cbCarrera.setSelectedIndex(0);
        }

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        btnGuardar.addActionListener(e -> {
            Carrera carrera = (Carrera) cbCarrera.getSelectedItem();
            if (carrera == null)
                return;
            for (int i = 0; i < modelo.getRowCount(); i++) {
                String nombrePiloto = (String) modelo.getValueAt(i, 0);
                Object posObj = modelo.getValueAt(i, 1);
                Integer posicion = null;
                if (posObj == null || posObj.toString().trim().isEmpty()) {
                    continue;
                }
                try {
                    // Solo acepta números enteros positivos
                    String posStr = posObj.toString().trim();
                    if (!posStr.matches("\\d+")) {
                        throw new NumberFormatException();
                    }
                    posicion = Integer.parseInt(posStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "La posición solo puede ser un número entero positivo.",
                            "Error de formato", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Boolean vueltaRapida = (Boolean) modelo.getValueAt(i, 2);
                Piloto piloto = null;
                for (AutoPiloto ap : carrera.getAutoPilotos()) {
                    if (ap.getPiloto().getNombreCompleto().equals(nombrePiloto)) {
                        piloto = ap.getPiloto();
                        break;
                    }
                }
                if (piloto != null) {
                    sistema.registrarResultadoCarrera(piloto, carrera, posicion, vueltaRapida != null && vueltaRapida);
                }
            }
            JOptionPane.showMessageDialog(dialogo, "Resultados guardados correctamente.");
            dialogo.dispose();
        });
        btnCancelar.addActionListener(e -> dialogo.dispose());

        panel.add(panelCarrera, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);
        dialogo.add(panel);
        dialogo.setVisible(true);
    }

    /**
     * Muestra el diálogo para registrar una nueva carrera.
     */
    private void mostrarRegistroCarrera() {
        JDialog dialogo = new JDialog(this, "Registrar Carrera", true);
        dialogo.setSize(700, 500);
        dialogo.setLocationRelativeTo(this);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelForm = new JPanel(new GridLayout(5, 2, 10, 10));

        JTextField txtFecha = new JTextField("yyyy/MM/dd");
        JTextField txtHora = new JTextField("HH:mm");
        JTextField txtVueltas = new JTextField();

        JComboBox<Circuito> cbCircuito = new JComboBox<>();

        for (Circuito c : sistema.getCircuitos()) {
            cbCircuito.addItem(c);
        }

        panelForm.add(new JLabel("Fecha:"));
        panelForm.add(txtFecha);
        panelForm.add(new JLabel("Hora:"));
        panelForm.add(txtHora);
        panelForm.add(new JLabel("Vueltas:"));
        panelForm.add(txtVueltas);
        panelForm.add(new JLabel("Circuito:"));
        panelForm.add(cbCircuito);

        JPanel panelParticipaciones = new JPanel(new BorderLayout(5, 5));
        panelParticipaciones.setBorder(BorderFactory.createTitledBorder("Participantes"));

        DefaultTableModel modeloTabla = new DefaultTableModel(
                new String[] { "Piloto", "Auto", "Escudería" }, 0);
        JTable tablaParticipantes = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaParticipantes);

        JPanel panelBotonesParticipantes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAgregarParticipante = new JButton("Agregar participante");
        JButton btnQuitarParticipante = new JButton("Quitar seleccionado");
        panelBotonesParticipantes.add(btnAgregarParticipante);
        panelBotonesParticipantes.add(btnQuitarParticipante);

        panelParticipaciones.add(scrollTabla, BorderLayout.CENTER);
        panelParticipaciones.add(panelBotonesParticipantes, BorderLayout.SOUTH);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        panelPrincipal.add(panelForm, BorderLayout.NORTH);
        panelPrincipal.add(panelParticipaciones, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        List<Object[]> participaciones = new java.util.ArrayList<>();

        btnAgregarParticipante.addActionListener(e -> agregarParticipante(modeloTabla, participaciones));

        btnQuitarParticipante.addActionListener(e -> {
            int fila = tablaParticipantes.getSelectedRow();
            if (fila >= 0) {
                modeloTabla.removeRow(fila);
                participaciones.remove(fila);
            }
        });

        btnGuardar.addActionListener(e -> {
            try {
                String fecha = txtFecha.getText().trim();
                String hora = txtHora.getText().trim();

                if (fecha.isEmpty() || hora.isEmpty()) {
                    JOptionPane.showMessageDialog(dialogo, "Fecha y hora son obligatorios");
                    return;
                }

                if (!fecha.matches("\\d{4}/\\d{2}/\\d{2}")) {
                    JOptionPane.showMessageDialog(dialogo, "Formato de fecha inválido (yyyy/MM/dd)");
                    return;
                }

                if (!hora.matches("\\d{2}:\\d{2}")) {
                    JOptionPane.showMessageDialog(dialogo, "Formato de hora inválido (HH:mm)");
                    return;
                }

                int vueltas = Integer.parseInt(txtVueltas.getText().trim());
                Circuito circuito = (Circuito) cbCircuito.getSelectedItem();

                Carrera carrera = new Carrera(fecha, vueltas, hora, circuito);
                sistema.RegistrarCarrera(carrera);

                for (Object[] p : participaciones) {
                    Piloto piloto = (Piloto) p[0];
                    Auto auto = (Auto) p[1];
                    String fechaAsignacion = (p.length > 3 && p[3] != null) ? p[3].toString() : fecha;
                    boolean ok = sistema.asignarPilotoACarrera(piloto, auto, carrera, fechaAsignacion);
                    if (!ok) {
                        // Validación fallida, mostrar error en pantalla y cancelar registro
                        if (!sistema.validarFechaAsignacionNoMayorQueCarrera(fechaAsignacion, carrera)) {
                            JOptionPane.showMessageDialog(dialogo,
                                    "Error: La fecha de asignación no puede ser posterior a la fecha de la carrera",
                                    "Error de asignación", JOptionPane.ERROR_MESSAGE);
                            return;
                        } else {
                            JOptionPane.showMessageDialog(dialogo,
                                    "Error al asignar piloto a carrera. Verifique los datos.",
                                    "Error de asignación", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }

                JOptionPane.showMessageDialog(dialogo,
                        "Carrera registrada con " + participaciones.size() + " participantes");
                dialogo.dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialogo, "Error: " + ex.getMessage());
            }
        });

        btnCancelar.addActionListener(e -> dialogo.dispose());

        dialogo.add(panelPrincipal);
        dialogo.setVisible(true);
    }

    /**
     * Agrega un participante a la carrera.
     * 
     * @param modelo          Modelo de la tabla de participantes
     * @param participaciones Lista de participaciones
     */
    private void agregarParticipante(DefaultTableModel modelo, List<Object[]> participaciones) {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));

        JComboBox<Escuderia> cbEscuderia = new JComboBox<>();
        for (Escuderia e : sistema.getEscuderias()) {
            cbEscuderia.addItem(e);
        }

        JComboBox<Piloto> cbPiloto = new JComboBox<>();
        JComboBox<Auto> cbAuto = new JComboBox<>();
        JTextField txtFechaAsignacion = new JTextField();

        cbEscuderia.addActionListener(e -> {
            cbPiloto.removeAllItems();
            cbAuto.removeAllItems();

            Escuderia escuderia = (Escuderia) cbEscuderia.getSelectedItem();
            if (escuderia != null) {
                for (Piloto p : escuderia.getPilotosActuales()) {
                    cbPiloto.addItem(p);
                }
                for (Auto a : escuderia.getAutos()) {
                    cbAuto.addItem(a);
                }
            }
        });

        panel.add(new JLabel("Escudería:"));
        panel.add(cbEscuderia);
        panel.add(new JLabel("Piloto:"));
        panel.add(cbPiloto);
        panel.add(new JLabel("Auto:"));
        panel.add(cbAuto);
        panel.add(new JLabel("Fecha asignación (yyyy/MM/dd):"));
        panel.add(txtFechaAsignacion);

        if (cbEscuderia.getItemCount() > 0) {
            cbEscuderia.setSelectedIndex(0);
        }

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Agregar participante",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            Piloto piloto = (Piloto) cbPiloto.getSelectedItem();
            Auto auto = (Auto) cbAuto.getSelectedItem();
            Escuderia escuderia = (Escuderia) cbEscuderia.getSelectedItem();
            String fechaAsignacion = txtFechaAsignacion.getText().trim();

            if (piloto != null && auto != null && escuderia != null) {
                if (fechaAsignacion.isEmpty() || !fechaAsignacion.matches("\\d{4}/\\d{2}/\\d{2}")) {
                    JOptionPane.showMessageDialog(this,
                            "La fecha de asignación es obligatoria y debe tener formato yyyy/MM/dd.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Object[] participacion = { piloto, auto, escuderia, fechaAsignacion };
                participaciones.add(participacion);
                modelo.addRow(new Object[] {
                        piloto.getNombreCompleto(),
                        auto.getModelo(),
                        escuderia.getNombre()
                });
            }
        }
    }

    /**
     * Muestra el ranking de pilotos ordenado por puntos.
     */
    private void mostrarRanking() {
        List<PilotoRanking> ranking = sistema.obtenerRankingPilotos();

        if (ranking.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay pilotos registrados");
            return;
        }

        JDialog dialogo = new JDialog(this, "Ranking de Pilotos", true);
        dialogo.setSize(600, 450);
        dialogo.setLocationRelativeTo(this);

        String[] columnas = { "Pos", "Piloto", "Puntos" };
        Object[][] datos = new Object[ranking.size()][3];

        for (int i = 0; i < ranking.size(); i++) {
            PilotoRanking pr = ranking.get(i);
            datos[i][0] = (i + 1) + "°";
            datos[i][1] = pr.getPiloto().getNombreCompleto();
            datos[i][2] = pr.getPuntosTotales();
        }

        JTable tabla = new JTable(datos, columnas);
        tabla.setFont(new Font("Arial", Font.PLAIN, 14));
        tabla.setRowHeight(30);
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));

        JScrollPane scroll = new JScrollPane(tabla);
        dialogo.add(scroll);
        dialogo.setVisible(true);
    }

    /**
     * Muestra el menú de informes disponibles.
     */
    private void mostrarMenuInformes() {
        JDialog dialog = new JDialog(this, "Informes", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(350, 350);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel label = new JLabel("Seleccione el tipo de informe:");
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        panel.add(label);

        JButton btnResultadosPorFecha = new JButton("Resultados por fecha");
        JButton btnMecanicosPorEscuderia = new JButton("Mecánicos por escudería");
        JButton btnHistoricoPiloto = new JButton("Histórico de piloto");
        JButton btnAutosPorEscuderia = new JButton("Autos por escudería");
        JButton btnParticipacionesPiloto = new JButton("Participaciones piloto en circuito");
        JButton btnCarrerasEnCircuito = new JButton("Carreras en circuito");
        JButton btnCancelar = new JButton("Cancelar");

        Dimension btnDim = new Dimension(250, 35);
        JButton[] botones = { btnResultadosPorFecha, btnMecanicosPorEscuderia, btnHistoricoPiloto,
                btnAutosPorEscuderia, btnParticipacionesPiloto, btnCarrerasEnCircuito, btnCancelar };
        for (JButton b : botones) {
            b.setMaximumSize(btnDim);
            b.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(b);
            panel.add(Box.createVerticalStrut(8));
        }

        btnResultadosPorFecha.addActionListener(e -> {
            dialog.dispose();
            mostrarInformeResultados();
        });
        btnMecanicosPorEscuderia.addActionListener(e -> {
            dialog.dispose();
            mostrarInformeMecanicos();
        });
        btnHistoricoPiloto.addActionListener(e -> {
            dialog.dispose();
            mostrarInformeHistorico();
        });
        btnAutosPorEscuderia.addActionListener(e -> {
            dialog.dispose();
            mostrarInformeAutosPorEscuderia();
        });
        btnParticipacionesPiloto.addActionListener(e -> {
            dialog.dispose();
            mostrarInformeParticipacionesPiloto();
        });
        btnCarrerasEnCircuito.addActionListener(e -> {
            dialog.dispose();
            mostrarInformeCarrerasCircuito();
        });
        btnCancelar.addActionListener(e -> dialog.dispose());

        dialog.setContentPane(panel);
        dialog.setResizable(false);
        dialog.setVisible(true);
    }

    /**
     * Muestra el informe de resultados por rango de fechas.
     */
    private void mostrarInformeResultados() {
        JDialog dialogo = new JDialog(this, "Informe de Resultados", true);
        dialogo.setSize(700, 500);
        dialogo.setLocationRelativeTo(this);

        JPanel panelTop = new JPanel(new GridLayout(2, 2, 10, 10));
        panelTop.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField txtDesde = new JTextField("2025/01/01");
        JTextField txtHasta = new JTextField("2025/12/31");

        panelTop.add(new JLabel("Desde:"));
        panelTop.add(txtDesde);
        panelTop.add(new JLabel("Hasta:"));
        panelTop.add(txtHasta);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setMargin(new Insets(5, 5, 5, 5));
        JScrollPane scroll = new JScrollPane(area);

        JButton btnGenerar = new JButton("Generar");
        btnGenerar.addActionListener(e -> {
            String desde = txtDesde.getText().trim();
            String hasta = txtHasta.getText().trim();

            if (!desde.matches("\\d{4}/\\d{2}/\\d{2}") || !hasta.matches("\\d{4}/\\d{2}/\\d{2}")) {
                JOptionPane.showMessageDialog(dialogo, "Formato de fecha inválido (yyyy/MM/dd)");
                return;
            }

            if (desde.compareTo(hasta) > 0) {
                JOptionPane.showMessageDialog(dialogo, "La fecha inicial debe ser menor o igual a la final");
                return;
            }

            List<String> informe = sistema.generarInformeResultadosPorFecha(desde, hasta);
            area.setText(String.join("\n", informe));
        });

        dialogo.setLayout(new BorderLayout(10, 10));
        dialogo.add(panelTop, BorderLayout.NORTH);
        dialogo.add(scroll, BorderLayout.CENTER);
        dialogo.add(btnGenerar, BorderLayout.SOUTH);

        dialogo.setVisible(true);
    }

    /**
     * Muestra el informe de mecánicos por escudería.
     */
    private void mostrarInformeMecanicos() {
        if (sistema.getEscuderias().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay escuderías");
            return;
        }

        Escuderia escuderia = (Escuderia) JOptionPane.showInputDialog(
                this, "Seleccione escudería:", "Mecánicos",
                JOptionPane.QUESTION_MESSAGE, null,
                sistema.getEscuderias().toArray(),
                sistema.getEscuderias().get(0));

        if (escuderia != null) {
            List<String> informe = sistema.generarInformeMecanicosPorEscuderia(escuderia);

            JTextArea area = new JTextArea(String.join("\n", informe));
            area.setEditable(false);
            area.setFont(new Font("Arial", Font.PLAIN, 13));
            area.setMargin(new Insets(10, 10, 10, 10));

            JScrollPane scroll = new JScrollPane(area);
            scroll.setPreferredSize(new Dimension(500, 300));

            JOptionPane.showMessageDialog(this, scroll,
                    "Mecánicos - " + escuderia.getNombre(),
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Muestra el histórico de victorias y podios de un piloto.
     */
    private void mostrarInformeHistorico() {
        if (sistema.getPilotos().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay pilotos registrados");
            return;
        }

        Piloto piloto = (Piloto) JOptionPane.showInputDialog(
                this, "Seleccione piloto:", "Histórico",
                JOptionPane.QUESTION_MESSAGE, null,
                sistema.getPilotos().toArray(),
                sistema.getPilotos().get(0));

        if (piloto != null) {
            List<String> hist = sistema.obtenerHistoricoPorPiloto(piloto);

            if (hist.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No hay datos históricos para " + piloto.getNombreCompleto());
                return;
            }

            JTextArea area = new JTextArea(String.join("\n", hist));
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 12));
            area.setMargin(new Insets(5, 5, 5, 5));

            JScrollPane scroll = new JScrollPane(area);
            scroll.setPreferredSize(new Dimension(500, 400));

            JOptionPane.showMessageDialog(this, scroll,
                    "Histórico - " + piloto.getNombreCompleto(),
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Muestra el informe de autos utilizados por una escudería.
     */
    private void mostrarInformeAutosPorEscuderia() {
        if (sistema.getEscuderias().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay escuderías registradas");
            return;
        }

        Escuderia escuderia = (Escuderia) JOptionPane.showInputDialog(
                this, "Seleccione escudería:", "Autos por Escudería",
                JOptionPane.QUESTION_MESSAGE, null,
                sistema.getEscuderias().toArray(),
                sistema.getEscuderias().get(0));

        if (escuderia != null) {
            List<AutoCarreras> autos = sistema.obtenerAutosPorEscuderia(escuderia);

            if (autos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Esta escudería no tiene autos registrados");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("=== AUTOS DE ").append(escuderia.getNombre()).append(" ===\n\n");

            for (AutoCarreras ac : autos) {
                sb.append("🏎️ ").append(ac.getAuto().getModelo()).append("\n");
                sb.append("   Carreras: ").append(ac.getCarreras().size()).append("\n");
                for (Carrera c : ac.getCarreras()) {
                    sb.append("   - ").append(c.getNombreCarrera())
                            .append(" (").append(c.getFechaRealizacion()).append(")\n");
                }
                sb.append("\n");
            }

            JTextArea area = new JTextArea(sb.toString());
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 12));
            area.setMargin(new Insets(10, 10, 10, 10));

            JScrollPane scroll = new JScrollPane(area);
            scroll.setPreferredSize(new Dimension(550, 400));

            JOptionPane.showMessageDialog(this, scroll,
                    "Autos - " + escuderia.getNombre(),
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Muestra el informe de participaciones de un piloto en un circuito.
     */
    private void mostrarInformeParticipacionesPiloto() {
        if (sistema.getPilotos().isEmpty() || sistema.getCircuitos().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay pilotos o circuitos registrados");
            return;
        }

        Piloto piloto = (Piloto) JOptionPane.showInputDialog(
                this, "Seleccione piloto:", "Participaciones",
                JOptionPane.QUESTION_MESSAGE, null,
                sistema.getPilotos().toArray(),
                sistema.getPilotos().get(0));

        if (piloto == null)
            return;

        Circuito circuito = (Circuito) JOptionPane.showInputDialog(
                this, "Seleccione circuito:", "Participaciones",
                JOptionPane.QUESTION_MESSAGE, null,
                sistema.getCircuitos().toArray(),
                sistema.getCircuitos().get(0));

        if (circuito != null) {
            int cantidad = sistema.obtenerParticipacionesPilotoEnCircuito(piloto, circuito);

            String mensaje = String.format(
                    "El piloto %s corrió %d vez/veces en %s",
                    piloto.getNombreCompleto(),
                    cantidad,
                    circuito.getNombre());

            JOptionPane.showMessageDialog(this, mensaje,
                    "Participaciones",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Muestra el informe de cantidad de carreras en un circuito.
     */
    private void mostrarInformeCarrerasCircuito() {
        if (sistema.getCircuitos().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay circuitos registrados");
            return;
        }

        Circuito circuito = (Circuito) JOptionPane.showInputDialog(
                this, "Seleccione circuito:", "Carreras en Circuito",
                JOptionPane.QUESTION_MESSAGE, null,
                sistema.getCircuitos().toArray(),
                sistema.getCircuitos().get(0));

        if (circuito != null) {
            int cantidad = sistema.cantidadCarrerasEnCircuito(circuito);

            String mensaje = String.format(
                    "Se corrieron %d carreras en %s",
                    cantidad,
                    circuito.getNombre());

            JOptionPane.showMessageDialog(this, mensaje,
                    "Carreras en Circuito",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
