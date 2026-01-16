package vista;

import controlador.ControladorAsignaciones;
import controlador.ControladorBus;
import controlador.ControladorConductor;
import controlador.ControladorRuta;
import modelo.Bus;
import modelo.Conductor;
import modelo.Ruta;
import modelo.Tiene;
import modelo.TieneRuta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

public class AsignacionWindow extends JFrame {

    private ControladorAsignaciones ctrlAsignaciones;
    private ControladorBus ctrlBus;
    private ControladorConductor ctrlConductor;
    private ControladorRuta ctrlRuta;

    // Componentes Conductor–Bus CON COLA DE PRIORIDAD
    private JComboBox<String> cbConductorAgregar;
    private JComboBox<String> cbBusConductor;
    private JTextField txtFecha;
    private JTextField txtIdAsignacion; // Para actualizar/eliminar
    private JTable tablaConductorBus;
    private DefaultTableModel modeloConductorBus;
    private JTextArea txtAreaCola;
    private JLabel lblCantidadEnCola;

    // Componentes Ruta–Bus
    private JComboBox<String> cbBusRuta;
    private JComboBox<String> cbRuta;
    private JTextField txtHoraSalida;
    private JTextField txtHoraLlegada;
    private JTextField txtIdRutaAsignacion; // Para actualizar/eliminar
    private JTable tablaRutaBus;
    private DefaultTableModel modeloRutaBus;

    public AsignacionWindow() {
        ctrlAsignaciones = new ControladorAsignaciones();
        ctrlBus = new ControladorBus();
        ctrlConductor = new ControladorConductor();
        ctrlRuta = new ControladorRuta();

        initComponents();
        cargarCombos();
        cargarTablas();
        actualizarVistaCola();
    }

    // ===== BOTÓN BONITO =====
    class ColorButton extends JButton {
        private Color backgroundColor;
        private Color hoverColor;
        private boolean hover;

        public ColorButton(String text, Color bg, Color hoverColor) {
            super(text);
            this.backgroundColor = bg;
            this.hoverColor = hoverColor;
            this.hover = false;

            try {
                setFont(new Font("Segoe UI Emoji", Font.BOLD, 13));
            } catch (Exception e) {
                setFont(new Font("Segoe UI", Font.BOLD, 13));
            }

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setForeground(Color.WHITE);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(hover ? hoverColor : backgroundColor);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 18, 18));

            super.paintComponent(g);
            g2.dispose();
        }
    }

    private void initComponents() {
        setTitle("Asignaciones - Conductores y Rutas (CRUD Completo)");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // ===== HEADER CON DEGRADADO =====
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(
                        0, 0, new Color(236, 72, 153),
                        getWidth(), 0, new Color(219, 39, 119)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(0, 110));
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitulo = new JLabel("🧩 Asignaciones con Cola de Prioridad - CRUD Completo");
        try {
            lblTitulo.setFont(new Font("Segoe UI Emoji", Font.BOLD, 22));
        } catch (Exception e) {
            lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        }
        lblTitulo.setForeground(Color.WHITE);

        header.add(lblTitulo, BorderLayout.WEST);

        // ===== TABS =====
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabs.addTab("🚦 Cola de Conductores", crearPanelConductorBus());
        tabs.addTab("🛣️ Asignar Rutas", crearPanelRutaBus());

        add(header, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }

    // =========================
    // TAB 1: CONDUCTOR – BUS CON COLA Y CRUD
    // =========================
    private JPanel crearPanelConductorBus() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(249, 250, 251));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // PANEL IZQUIERDO: Gestión de Cola
        JPanel panelIzq = new JPanel(new BorderLayout(10, 10));
        panelIzq.setPreferredSize(new Dimension(380, 0));

        // Agregar conductor a cola
        JPanel panelAgregar = new JPanel();
        panelAgregar.setBackground(Color.WHITE);
        panelAgregar.setBorder(BorderFactory.createTitledBorder("➕ Agregar a Cola de Espera"));
        panelAgregar.setLayout(new BorderLayout(10, 10));
        panelAgregar.setPreferredSize(new Dimension(0, 120));

        JPanel formAgregar = new JPanel(new BorderLayout(5, 5));
        formAgregar.setBackground(Color.WHITE);
        formAgregar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblSeleccionar = new JLabel("Seleccionar conductor:");
        cbConductorAgregar = new JComboBox<>();
        
        ColorButton btnAgregarCola = new ColorButton("➕ Agregar a Cola",
                new Color(16, 185, 129), new Color(5, 150, 105));
        btnAgregarCola.addActionListener(e -> agregarConductorACola());

        formAgregar.add(lblSeleccionar, BorderLayout.NORTH);
        formAgregar.add(cbConductorAgregar, BorderLayout.CENTER);
        
        panelAgregar.add(formAgregar, BorderLayout.CENTER);
        panelAgregar.add(btnAgregarCola, BorderLayout.SOUTH);

        // Vista de la cola
        JPanel panelCola = new JPanel(new BorderLayout(5, 5));
        panelCola.setBackground(Color.WHITE);
        panelCola.setBorder(BorderFactory.createTitledBorder("📋 Conductores en Espera"));

        lblCantidadEnCola = new JLabel("En cola: 0");
        lblCantidadEnCola.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblCantidadEnCola.setForeground(new Color(219, 39, 119));

        txtAreaCola = new JTextArea(12, 20);
        txtAreaCola.setEditable(false);
        txtAreaCola.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane scrollCola = new JScrollPane(txtAreaCola);

        JPanel panelBotonesCola = new JPanel(new GridLayout(1, 2, 5, 0));
        panelBotonesCola.setBackground(Color.WHITE);
        
        ColorButton btnRemoverCola = new ColorButton("➖ Remover Seleccionado",
                new Color(234, 179, 8), new Color(202, 138, 4));
        btnRemoverCola.addActionListener(e -> removerDeCola());
        
        ColorButton btnLimpiarCola = new ColorButton("🧹 Limpiar Cola",
                new Color(239, 68, 68), new Color(220, 38, 38));
        btnLimpiarCola.addActionListener(e -> limpiarCola());

        panelBotonesCola.add(btnRemoverCola);
        panelBotonesCola.add(btnLimpiarCola);

        panelCola.add(lblCantidadEnCola, BorderLayout.NORTH);
        panelCola.add(scrollCola, BorderLayout.CENTER);
        panelCola.add(panelBotonesCola, BorderLayout.SOUTH);

        panelIzq.add(panelAgregar, BorderLayout.NORTH);
        panelIzq.add(panelCola, BorderLayout.CENTER);

        // PANEL DERECHO: Asignación y CRUD
        JPanel panelDer = new JPanel(new BorderLayout(10, 10));

        // Formulario de asignación
        JPanel panelForm = new JPanel();
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("🚌 Gestión de Asignaciones Conductor-Bus"));
        panelForm.setLayout(new GridLayout(3, 2, 10, 10));
        panelForm.setPreferredSize(new Dimension(0, 130));

        JLabel lblId = new JLabel("ID Asignación:");
        JLabel lblBus = new JLabel("Bus (placa):");
        JLabel lblFecha = new JLabel("Fecha (YYYY-MM-DD):");

        txtIdAsignacion = new JTextField();
        txtIdAsignacion.setEditable(false);
        cbBusConductor = new JComboBox<>();
        txtFecha = new JTextField();

        panelForm.add(lblId);
        panelForm.add(txtIdAsignacion);
        panelForm.add(lblBus);
        panelForm.add(cbBusConductor);
        panelForm.add(lblFecha);
        panelForm.add(txtFecha);

        // TABLA de asignaciones realizadas
        String[] columnas = {"ID", "Fecha", "Cédula", "Placa"};
        modeloConductorBus = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaConductorBus = new JTable(modeloConductorBus);
        tablaConductorBus.setRowHeight(26);
        tablaConductorBus.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Listener para cargar datos al seleccionar fila
        tablaConductorBus.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarFormularioConductorBus();
            }
        });
        
        tablaConductorBus.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaConductorBus.getTableHeader().setBackground(new Color(252, 231, 243));
        tablaConductorBus.getTableHeader().setForeground(new Color(219, 39, 119));
        
        JScrollPane scroll = new JScrollPane(tablaConductorBus);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        // BOTONES CRUD
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(Color.WHITE);

        ColorButton btnNuevo = new ColorButton("🧹 Nuevo",
                new Color(107, 114, 128), new Color(156, 163, 175));
        btnNuevo.addActionListener(e -> limpiarFormularioConductorBus());

        ColorButton btnAsignarSiguiente = new ColorButton("✅ Asignar Siguiente Cola",
                new Color(34, 197, 94), new Color(22, 163, 74));
        btnAsignarSiguiente.addActionListener(e -> asignarSiguienteConductor());

        ColorButton btnEliminar = new ColorButton("🗑️ Eliminar",
                new Color(239, 68, 68), new Color(220, 38, 38));
        btnEliminar.addActionListener(e -> eliminarAsignacionConductor());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnAsignarSiguiente);
        panelBotones.add(btnEliminar);

        panelDer.add(panelForm, BorderLayout.NORTH);
        panelDer.add(scroll, BorderLayout.CENTER);
        panelDer.add(panelBotones, BorderLayout.SOUTH);

        // SPLIT: Izquierda (cola) | Derecha (asignaciones)
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelIzq, panelDer);
        split.setDividerLocation(400);
        
        panel.add(split, BorderLayout.CENTER);

        return panel;
    }

    // ========== MÉTODOS DE COLA ==========

    private void agregarConductorACola() {
        if (cbConductorAgregar.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un conductor.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String itemConductor = cbConductorAgregar.getSelectedItem().toString();
        String cedula = itemConductor.split(" - ")[0].trim();

        boolean ok = ctrlAsignaciones.agregarConductorACola(cedula);
        if (ok) {
            JOptionPane.showMessageDialog(this, "✅ Conductor agregado a la cola de espera.");
            actualizarVistaCola();
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ El conductor ya está en la cola o no existe.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void removerDeCola() {
        String input = JOptionPane.showInputDialog(this, 
                "Ingresa la cédula del conductor a remover de la cola:");
        
        if (input == null || input.trim().isEmpty()) {
            return;
        }

        boolean ok = ctrlAsignaciones.removerConductorDeCola(input.trim());
        if (ok) {
            JOptionPane.showMessageDialog(this, "✅ Conductor removido de la cola.");
            actualizarVistaCola();
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ No se encontró el conductor en la cola.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void asignarSiguienteConductor() {
        if (cbBusConductor.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un bus.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String fechaStr = txtFecha.getText().trim();
        if (fechaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa la fecha de asignación.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Date fecha = Date.valueOf(fechaStr);
            String placa = cbBusConductor.getSelectedItem().toString();

            boolean ok = ctrlAsignaciones.asignarSiguienteConductorABus(fecha, placa);
            if (ok) {
                JOptionPane.showMessageDialog(this, 
                    "✅ Conductor asignado correctamente (primero en la cola).");
                cargarTablaConductorBus();
                actualizarVistaCola();
                limpiarFormularioConductorBus();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "⚠️ No hay conductores en la cola de espera.",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Usa YYYY-MM-DD.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCola() {
        int conf = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas limpiar toda la cola?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (conf == JOptionPane.YES_OPTION) {
            ctrlAsignaciones.limpiarCola();
            JOptionPane.showMessageDialog(this, "🧹 Cola limpiada.");
            actualizarVistaCola();
        }
    }

    private void actualizarVistaCola() {
        List<String> conductores = ctrlAsignaciones.listarConductoresEnEspera();
        int cantidad = ctrlAsignaciones.cantidadConductoresEnEspera();
        
        lblCantidadEnCola.setText("En cola: " + cantidad);
        
        if (conductores.isEmpty()) {
            txtAreaCola.setText("--- Cola vacía ---\nNo hay conductores esperando asignación.");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("📋 ORDEN DE PRIORIDAD (FIFO):\n");
            sb.append("═".repeat(35)).append("\n\n");
            
            for (String c : conductores) {
                sb.append(c).append("\n");
            }
            
            txtAreaCola.setText(sb.toString());
        }
    }

    // ========== MÉTODOS CRUD CONDUCTOR-BUS ==========

    private void limpiarFormularioConductorBus() {
        txtIdAsignacion.setText("");
        txtFecha.setText("");
        tablaConductorBus.clearSelection();
    }

    private void cargarFormularioConductorBus() {
        int fila = tablaConductorBus.getSelectedRow();
        if (fila >= 0) {
            txtIdAsignacion.setText(modeloConductorBus.getValueAt(fila, 0).toString());
            txtFecha.setText(modeloConductorBus.getValueAt(fila, 1).toString());
        }
    }

    private void eliminarAsignacionConductor() {
        String idStr = txtIdAsignacion.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Selecciona una asignación de la tabla para eliminar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int conf = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas eliminar esta asignación?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (conf == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(idStr);
                boolean ok = ctrlAsignaciones.eliminarAsignacionConductor(id);
                if (ok) {
                    JOptionPane.showMessageDialog(this, "✅ Asignación eliminada correctamente.");
                    cargarTablaConductorBus();
                    limpiarFormularioConductorBus();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Error al eliminar asignación.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarTablaConductorBus() {
        modeloConductorBus.setRowCount(0);
        List<Tiene> lista = ctrlAsignaciones.listarAsignacionesConductorBus();
        for (Tiene t : lista) {
            Object[] fila = {
                    t.getId(),
                    t.getFecha(),
                    t.getCedula(),
                    t.getPlaca()
            };
            modeloConductorBus.addRow(fila);
        }
    }

    // =========================
    // TAB 2: RUTA – BUS CON CRUD
    // =========================
    private JPanel crearPanelRutaBus() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(249, 250, 251));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // FORMULARIO
        JPanel panelForm = new JPanel();
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("🛣️ Gestión de Asignaciones Ruta-Bus"));
        panelForm.setLayout(new GridLayout(5, 2, 10, 10));
        panelForm.setPreferredSize(new Dimension(0, 200));

        JLabel lblId = new JLabel("ID Asignación:");
        JLabel lblBus = new JLabel("Bus (placa):");
        JLabel lblRuta = new JLabel("Ruta (id - nombre):");
        JLabel lblHoraSalida = new JLabel("Hora salida (HH:MM:SS):");
        JLabel lblHoraLlegada = new JLabel("Hora llegada (HH:MM:SS):");

        txtIdRutaAsignacion = new JTextField();
        txtIdRutaAsignacion.setEditable(false);
        cbBusRuta = new JComboBox<>();
        cbRuta = new JComboBox<>();
        txtHoraSalida = new JTextField();
        txtHoraLlegada = new JTextField();

        panelForm.add(lblId);
        panelForm.add(txtIdRutaAsignacion);
        panelForm.add(lblBus);
        panelForm.add(cbBusRuta);
        panelForm.add(lblRuta);
        panelForm.add(cbRuta);
        panelForm.add(lblHoraSalida);
        panelForm.add(txtHoraSalida);
        panelForm.add(lblHoraLlegada);
        panelForm.add(txtHoraLlegada);

        // TABLA
        String[] columnas = {"ID", "Placa", "ID Ruta", "Hora Salida", "Hora Llegada"};
        modeloRutaBus = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaRutaBus = new JTable(modeloRutaBus);
        tablaRutaBus.setRowHeight(26);
        tablaRutaBus.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Listener para cargar datos al seleccionar
        tablaRutaBus.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarFormularioRutaBus();
            }
        });
        
        tablaRutaBus.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaRutaBus.getTableHeader().setBackground(new Color(252, 231, 243));
        tablaRutaBus.getTableHeader().setForeground(new Color(219, 39, 119));
        
        JScrollPane scroll = new JScrollPane(tablaRutaBus);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        // BOTONES CRUD
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotones.setBackground(Color.WHITE);

        ColorButton btnNuevo = new ColorButton("🧹 Nuevo",
                new Color(107, 114, 128), new Color(156, 163, 175));
        btnNuevo.addActionListener(e -> limpiarFormularioRutaBus());

        ColorButton btnGuardar = new ColorButton("💾 Guardar",
                new Color(34, 197, 94), new Color(22, 163, 74));
        btnGuardar.addActionListener(e -> asignarRutaABus());

        ColorButton btnActualizar = new ColorButton("✏️ Actualizar",
                new Color(59, 130, 246), new Color(37, 99, 235));
        btnActualizar.addActionListener(e -> actualizarAsignacionRuta());

        ColorButton btnEliminar = new ColorButton("🗑️ Eliminar",
                new Color(239, 68, 68), new Color(220, 38, 38));
        btnEliminar.addActionListener(e -> eliminarAsignacionRuta());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);

        panel.add(panelForm, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(panelBotones, BorderLayout.SOUTH);

        return panel;
    }

    // ========== MÉTODOS CRUD RUTA-BUS ==========

    private void limpiarFormularioRutaBus() {
        txtIdRutaAsignacion.setText("");
        txtHoraSalida.setText("");
        txtHoraLlegada.setText("");
        tablaRutaBus.clearSelection();
    }

    private void cargarFormularioRutaBus() {
        int fila = tablaRutaBus.getSelectedRow();
        if (fila >= 0) {
            txtIdRutaAsignacion.setText(modeloRutaBus.getValueAt(fila, 0).toString());
            
            String placa = modeloRutaBus.getValueAt(fila, 1).toString();
            cbBusRuta.setSelectedItem(placa);
            
            String idRuta = modeloRutaBus.getValueAt(fila, 2).toString();
            // Buscar en el combo la ruta que empiece con ese ID
            for (int i = 0; i < cbRuta.getItemCount(); i++) {
                if (cbRuta.getItemAt(i).startsWith(idRuta + " -")) {
                    cbRuta.setSelectedIndex(i);
                    break;
                }
            }
            
            txtHoraSalida.setText(modeloRutaBus.getValueAt(fila, 3).toString());
            txtHoraLlegada.setText(modeloRutaBus.getValueAt(fila, 4).toString());
        }
    }

    private void asignarRutaABus() {
        try {
            if (cbBusRuta.getSelectedItem() == null || cbRuta.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Selecciona un bus y una ruta.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String placa = cbBusRuta.getSelectedItem().toString();
            String rutaItem = cbRuta.getSelectedItem().toString();
            String idRutaStr = rutaItem.split(" - ")[0].trim();
            int idRuta = Integer.parseInt(idRutaStr);

            String hSalidaStr = txtHoraSalida.getText().trim();
            String hLlegadaStr = txtHoraLlegada.getText().trim();

            if (hSalidaStr.isEmpty() || hLlegadaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa ambas horas (salida y llegada).",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Time horaSalida = Time.valueOf(hSalidaStr);
            Time horaLlegada = Time.valueOf(hLlegadaStr);

            boolean ok = ctrlAsignaciones.asignarRutaABus(horaSalida, horaLlegada, placa, idRuta);
            if (ok) {
                JOptionPane.showMessageDialog(this, "✅ Ruta asignada correctamente al bus.");
                cargarTablaRutaBus();
                limpiarFormularioRutaBus();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al asignar ruta.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Formato de hora inválido. Usa HH:MM:SS.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarAsignacionRuta() {
        String idStr = txtIdRutaAsignacion.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona una asignación de la tabla para actualizar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            if (cbBusRuta.getSelectedItem() == null || cbRuta.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Selecciona un bus y una ruta.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = Integer.parseInt(idStr);
            String placa = cbBusRuta.getSelectedItem().toString();
            String rutaItem = cbRuta.getSelectedItem().toString();
            String idRutaStr = rutaItem.split(" - ")[0].trim();
            int idRuta = Integer.parseInt(idRutaStr);

            String hSalidaStr = txtHoraSalida.getText().trim();
            String hLlegadaStr = txtHoraLlegada.getText().trim();

            if (hSalidaStr.isEmpty() || hLlegadaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa ambas horas (salida y llegada).",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Time horaSalida = Time.valueOf(hSalidaStr);
            Time horaLlegada = Time.valueOf(hLlegadaStr);

            boolean ok = ctrlAsignaciones.actualizarAsignacionRuta(id, horaSalida, horaLlegada, placa, idRuta);
            if (ok) {
                JOptionPane.showMessageDialog(this, "✅ Asignación actualizada correctamente.");
                cargarTablaRutaBus();
                limpiarFormularioRutaBus();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al actualizar asignación.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Formato de hora inválido. Usa HH:MM:SS.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarAsignacionRuta() {
        String idStr = txtIdRutaAsignacion.getText().trim();
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona una asignación de la tabla para eliminar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int conf = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas eliminar esta asignación?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (conf == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(idStr);
                boolean ok = ctrlAsignaciones.eliminarAsignacionRuta(id);
                if (ok) {
                    JOptionPane.showMessageDialog(this, "✅ Asignación eliminada correctamente.");
                    cargarTablaRutaBus();
                    limpiarFormularioRutaBus();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Error al eliminar asignación.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarTablaRutaBus() {
        modeloRutaBus.setRowCount(0);
        List<TieneRuta> lista = ctrlAsignaciones.listarAsignacionesRutaBus();
        for (TieneRuta tr : lista) {
            Object[] fila = {
                    tr.getId(),
                    tr.getPlaca(),
                    tr.getIdRuta(),
                    tr.getHoraSalida(),
                    tr.getHoraLlegada()
            };
            modeloRutaBus.addRow(fila);
        }
    }

    // ======================
    // CARGAR COMBOS Y TABLAS
    // ======================
    private void cargarCombos() {
        // Conductores para agregar a cola
        cbConductorAgregar.removeAllItems();
        List<Conductor> conductores = ctrlConductor.listarConductores();
        for (Conductor c : conductores) {
            cbConductorAgregar.addItem(c.getCedula() + " - " + c.getNombres() + " " + c.getApellidos());
        }

        // Buses
        cbBusConductor.removeAllItems();
        cbBusRuta.removeAllItems();
        List<Bus> buses = ctrlBus.listarBuses();
        for (Bus b : buses) {
            cbBusConductor.addItem(b.getPlaca());
            cbBusRuta.addItem(b.getPlaca());
        }

        // Rutas
        cbRuta.removeAllItems();
        List<Ruta> rutas = ctrlRuta.listarRutas();
        for (Ruta r : rutas) {
            cbRuta.addItem(r.getIdRuta() + " - " + r.getNombreRuta());
        }
    }

    private void cargarTablas() {
        cargarTablaConductorBus();
        cargarTablaRutaBus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AsignacionWindow().setVisible(true);
        });
    }
}