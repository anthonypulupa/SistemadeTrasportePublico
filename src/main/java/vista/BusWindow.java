package vista;

import controlador.ControladorBus;
import modelo.Bus;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class BusWindow extends JFrame {

    private ControladorBus controladorBus;

    private JTextField txtPlaca;
    private JLabel lblEstadoActual;  // ✅ CAMBIADO: Label para mostrar estado
    private JButton btnCambiarEstado; // ✅ NUEVO: Botón para cambiar estado
    private String estadoActual = "Activo"; // Estado en memoria
    private JTextField txtNumAsientos;
    private JTextField txtCapacidad;

    private JTable tablaBuses;
    private DefaultTableModel modeloTabla;

    public BusWindow() {
        controladorBus = new ControladorBus();
        initComponents();
        cargarBusesEnTabla();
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
                setFont(new Font("Segoe UI Emoji", Font.BOLD, 14));
            } catch (Exception e) {
                setFont(new Font("Segoe UI", Font.BOLD, 14));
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
        setTitle("Gestión de Buses");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // ===== HEADER =====
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(
                        0, 0, new Color(37, 99, 235),
                        getWidth(), 0, new Color(30, 64, 175)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(0, 110));
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitulo = new JLabel("🚌 Gestión de Buses");
        try {
            lblTitulo.setFont(new Font("Segoe UI Emoji", Font.BOLD, 26));
        } catch (Exception e) {
            lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        }
        lblTitulo.setForeground(Color.WHITE);

        header.add(lblTitulo, BorderLayout.WEST);

        // ===== FORMULARIO =====
        JPanel panelForm = new JPanel();
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Bus"));
        panelForm.setLayout(new GridBagLayout());
        panelForm.setPreferredSize(new Dimension(0, 140));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font fontLabel = new Font("Segoe UI", Font.PLAIN, 14);

        // Fila 1: Placa
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblPlaca = new JLabel("Placa:");
        lblPlaca.setFont(fontLabel);
        panelForm.add(lblPlaca, gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        txtPlaca = new JTextField();
        panelForm.add(txtPlaca, gbc);

        // Fila 1: Número de Asientos
        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0.0;
        JLabel lblNumAsientos = new JLabel("Número de Asientos:");
        lblNumAsientos.setFont(fontLabel);
        panelForm.add(lblNumAsientos, gbc);

        gbc.gridx = 3; gbc.gridy = 0; gbc.weightx = 1.0;
        txtNumAsientos = new JTextField();
        panelForm.add(txtNumAsientos, gbc);

        // Fila 2: Estado Actual (Label)
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        JLabel lblEstadoTexto = new JLabel("Estado Actual:");
        lblEstadoTexto.setFont(fontLabel);
        panelForm.add(lblEstadoTexto, gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        lblEstadoActual = new JLabel("● Activo");
        lblEstadoActual.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblEstadoActual.setForeground(new Color(34, 197, 94)); // Verde
        panelForm.add(lblEstadoActual, gbc);

        // Fila 2: Capacidad
        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0.0;
        JLabel lblCapacidad = new JLabel("Capacidad:");
        lblCapacidad.setFont(fontLabel);
        panelForm.add(lblCapacidad, gbc);

        gbc.gridx = 3; gbc.gridy = 1; gbc.weightx = 1.0;
        txtCapacidad = new JTextField();
        panelForm.add(txtCapacidad, gbc);

        // Fila 3: Botón Cambiar Estado (centrado, ocupa 2 columnas)
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.weightx = 0.0; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        
        btnCambiarEstado = new JButton("🔄 Cambiar Estado");
        btnCambiarEstado.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCambiarEstado.setBackground(new Color(59, 130, 246));
        btnCambiarEstado.setForeground(Color.WHITE);
        btnCambiarEstado.setFocusPainted(false);
        btnCambiarEstado.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCambiarEstado.setPreferredSize(new Dimension(180, 35));
        btnCambiarEstado.addActionListener(e -> cambiarEstado());
        
        panelForm.add(btnCambiarEstado, gbc);

        // ===== TABLA =====
        String[] columnas = {"Placa", "Estado", "N° Asientos", "Capacidad"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaBuses = new JTable(modeloTabla);
        tablaBuses.setRowHeight(26);
        tablaBuses.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaBuses.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarFormularioDesdeTabla();
            }
        });

        tablaBuses.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaBuses.getTableHeader().setBackground(new Color(239, 246, 255));
        tablaBuses.getTableHeader().setForeground(new Color(30, 64, 175));

        JScrollPane scrollTabla = new JScrollPane(tablaBuses);
        scrollTabla.setBorder(BorderFactory.createEmptyBorder());

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(new Color(245, 245, 245));
        centro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centro.add(panelForm, BorderLayout.NORTH);
        centro.add(scrollTabla, BorderLayout.CENTER);

        // ===== BOTONES =====
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));

        ColorButton btnNuevo = new ColorButton("🧹 Nuevo",
                new Color(107, 114, 128), new Color(156, 163, 175));
        ColorButton btnGuardar = new ColorButton("💾 Guardar",
                new Color(34, 197, 94), new Color(22, 163, 74));
        ColorButton btnActualizar = new ColorButton("✏️ Actualizar",
                new Color(59, 130, 246), new Color(37, 99, 235));
        ColorButton btnEliminar = new ColorButton("🗑️ Eliminar",
                new Color(239, 68, 68), new Color(220, 38, 38));
        ColorButton btnBuscar = new ColorButton("🔍 Buscar por placa",
                new Color(234, 179, 8), new Color(202, 138, 4));

        btnNuevo.addActionListener(e -> limpiarFormulario());
        btnGuardar.addActionListener(e -> guardarBus());
        btnActualizar.addActionListener(e -> actualizarBus());
        btnEliminar.addActionListener(e -> eliminarBus());
        btnBuscar.addActionListener(e -> buscarBus());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);

        // ===== ARMAR TODO =====
        add(header, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    // ================= MÉTODO PARA CAMBIAR ESTADO =================
    
    private void cambiarEstado() {
        if (estadoActual.equals("Activo")) {
            estadoActual = "No Activo";
            lblEstadoActual.setText("● No Activo");
            lblEstadoActual.setForeground(new Color(239, 68, 68)); // Rojo
        } else {
            estadoActual = "Activo";
            lblEstadoActual.setText("● Activo");
            lblEstadoActual.setForeground(new Color(34, 197, 94)); // Verde
        }
    }

    // ================= LÓGICA =================

    private void cargarBusesEnTabla() {
        modeloTabla.setRowCount(0);
        List<Bus> lista = controladorBus.listarBuses();
        for (Bus b : lista) {
            Object[] fila = {
                    b.getPlaca(),
                    b.getEstado(),
                    b.getNumAsientos(),
                    b.getCapacidad()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarFormulario() {
        txtPlaca.setText("");
        estadoActual = "Activo";
        lblEstadoActual.setText("● Activo");
        lblEstadoActual.setForeground(new Color(34, 197, 94));
        txtNumAsientos.setText("");
        txtCapacidad.setText("");
        tablaBuses.clearSelection();
    }

    private void cargarFormularioDesdeTabla() {
        int fila = tablaBuses.getSelectedRow();
        if (fila >= 0) {
            txtPlaca.setText(modeloTabla.getValueAt(fila, 0).toString());
            
            // ✅ CAMBIADO: Cargar estado desde la tabla
            String estadoTabla = modeloTabla.getValueAt(fila, 1).toString();
            estadoActual = estadoTabla;
            
            if (estadoActual.equals("Activo")) {
                lblEstadoActual.setText("● Activo");
                lblEstadoActual.setForeground(new Color(34, 197, 94)); // Verde
            } else {
                lblEstadoActual.setText("● No Activo");
                lblEstadoActual.setForeground(new Color(239, 68, 68)); // Rojo
            }
            
            txtNumAsientos.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtCapacidad.setText(modeloTabla.getValueAt(fila, 3).toString());
        }
    }

    private void guardarBus() {
        try {
            String placa = txtPlaca.getText().trim();
            int numAsientos = Integer.parseInt(txtNumAsientos.getText().trim());
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());

            if (placa.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "La placa es obligatoria.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean ok = controladorBus.registrarBus(placa, estadoActual, numAsientos, capacidad);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Bus registrado correctamente.");
                cargarBusesEnTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar bus.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Asientos y capacidad deben ser números enteros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarBus() {
        try {
            String placa = txtPlaca.getText().trim();
            int numAsientos = Integer.parseInt(txtNumAsientos.getText().trim());
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());

            if (placa.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Ingresa la placa del bus a actualizar.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean ok = controladorBus.actualizarBus(placa, estadoActual, numAsientos, capacidad);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Bus actualizado correctamente.");
                cargarBusesEnTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar bus.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Asientos y capacidad deben ser números enteros.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarBus() {
        String placa = txtPlaca.getText().trim();
        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa la placa del bus a eliminar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int conf = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas eliminar el bus con placa " + placa + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (conf == JOptionPane.YES_OPTION) {
            boolean ok = controladorBus.eliminarBus(placa);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Bus eliminado correctamente.");
                cargarBusesEnTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al eliminar bus (puede estar relacionado a asignaciones).",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void buscarBus() {
        String placa = txtPlaca.getText().trim();
        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingresa la placa a buscar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Bus b = controladorBus.buscarBus(placa);
        if (b != null) {
            estadoActual = b.getEstado();
            
            if (estadoActual.equals("Activo")) {
                lblEstadoActual.setText("● Activo");
                lblEstadoActual.setForeground(new Color(34, 197, 94));
            } else {
                lblEstadoActual.setText("● No Activo");
                lblEstadoActual.setForeground(new Color(239, 68, 68));
            }
            
            txtNumAsientos.setText(String.valueOf(b.getNumAsientos()));
            txtCapacidad.setText(String.valueOf(b.getCapacidad()));
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se encontró un bus con esa placa.",
                    "Información", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BusWindow().setVisible(true));
    }
}
