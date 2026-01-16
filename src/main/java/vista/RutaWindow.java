package vista;

import controlador.ControladorRuta;
import modelo.Ruta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class RutaWindow extends JFrame {

    private ControladorRuta controladorRuta;

    private JTextField txtIdRuta;
    private JTextField txtNombreRuta;
    private JTextField txtDistancia;
    private JTextField txtTiempoEstimado;

    private JTable tablaRutas;
    private DefaultTableModel modeloTabla;

    public RutaWindow() {
        controladorRuta = new ControladorRuta();
        initComponents();
        cargarRutasEnTabla();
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
        setTitle("Gestión de Rutas");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // ===== HEADER CON DEGRADADO =====
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(
                        0, 0, new Color(139, 92, 246),
                        getWidth(), 0, new Color(124, 58, 237)));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(0, 110));
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitulo = new JLabel("🛣️ Gestión de Rutas");
        try {
            lblTitulo.setFont(new Font("Segoe UI Emoji", Font.BOLD, 26));
        } catch (Exception e) {
            lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        }
        lblTitulo.setForeground(Color.WHITE);

        header.add(lblTitulo, BorderLayout.WEST);
        // ⚠️ NO SE AGREGA BOTÓN CERRAR

        // ===== FORMULARIO (ARRIBA) =====
        JPanel panelForm = new JPanel();
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos de la Ruta"));
        panelForm.setLayout(new GridLayout(4, 2, 10, 10));
        panelForm.setPreferredSize(new Dimension(0, 150));

        JLabel lblIdRuta = new JLabel("ID Ruta:");
        JLabel lblNombreRuta = new JLabel("Nombre Ruta:");
        JLabel lblDistancia = new JLabel("Distancia (km):");
        JLabel lblTiempoEstimado = new JLabel("Tiempo estimado:");

        Font fontLabel = new Font("Segoe UI", Font.PLAIN, 14);
        lblIdRuta.setFont(fontLabel);
        lblNombreRuta.setFont(fontLabel);
        lblDistancia.setFont(fontLabel);
        lblTiempoEstimado.setFont(fontLabel);

        txtIdRuta = new JTextField();
        txtIdRuta.setEditable(false); // porque es AUTO_INCREMENT
        txtNombreRuta = new JTextField();
        txtDistancia = new JTextField();
        txtTiempoEstimado = new JTextField();

        panelForm.add(lblIdRuta);
        panelForm.add(txtIdRuta);
        panelForm.add(lblNombreRuta);
        panelForm.add(txtNombreRuta);
        panelForm.add(lblDistancia);
        panelForm.add(txtDistancia);
        panelForm.add(lblTiempoEstimado);
        panelForm.add(txtTiempoEstimado);

        // ===== TABLA (CENTRO) =====
        String[] columnas = {"ID Ruta", "Nombre Ruta", "Distancia (km)", "Tiempo estimado"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaRutas = new JTable(modeloTabla);
        tablaRutas.setRowHeight(26);
        tablaRutas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaRutas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarFormularioDesdeTabla();
            }
        });

        tablaRutas.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaRutas.getTableHeader().setBackground(new Color(237, 233, 254));
        tablaRutas.getTableHeader().setForeground(new Color(124, 58, 237));

        JScrollPane scrollTabla = new JScrollPane(tablaRutas);
        scrollTabla.setBorder(BorderFactory.createEmptyBorder());

        // Panel centro que contiene formulario + tabla
        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));
        panelCentro.setBackground(new Color(245, 245, 245));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelCentro.add(panelForm, BorderLayout.NORTH);
        panelCentro.add(scrollTabla, BorderLayout.CENTER);

        // ===== BOTONES (ABAJO) =====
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

        btnNuevo.addActionListener(e -> limpiarFormulario());
        btnGuardar.addActionListener(e -> guardarRuta());
        btnActualizar.addActionListener(e -> actualizarRuta());
        btnEliminar.addActionListener(e -> eliminarRuta());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);

        // ===== ARMAR LA VENTANA =====
        add(header, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarRutasEnTabla() {
        modeloTabla.setRowCount(0);
        List<Ruta> lista = controladorRuta.listarRutas();
        for (Ruta r : lista) {
            Object[] fila = {
                    r.getIdRuta(),
                    r.getNombreRuta(),
                    r.getDistancia(),
                    r.getTiempoEstimado()
            };
            modeloTabla.addRow(fila);
        }
    }

    private void limpiarFormulario() {
        txtIdRuta.setText("");
        txtNombreRuta.setText("");
        txtDistancia.setText("");
        txtTiempoEstimado.setText("");
        tablaRutas.clearSelection();
    }

    private void cargarFormularioDesdeTabla() {
        int fila = tablaRutas.getSelectedRow();
        if (fila >= 0) {
            txtIdRuta.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNombreRuta.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtDistancia.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtTiempoEstimado.setText(modeloTabla.getValueAt(fila, 3).toString());
        }
    }

    private void guardarRuta() {
        try {
            String nombre = txtNombreRuta.getText().trim();
            String tiempo = txtTiempoEstimado.getText().trim();
            double distancia = Double.parseDouble(txtDistancia.getText().trim());

            if (nombre.isEmpty() || tiempo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean ok = controladorRuta.registrarRuta(distancia, nombre, tiempo);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Ruta registrada correctamente.");
                cargarRutasEnTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar ruta.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Distancia debe ser un número decimal.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarRuta() {
        try {
            if (txtIdRuta.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Selecciona una ruta de la tabla para actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idRuta = Integer.parseInt(txtIdRuta.getText().trim());
            String nombre = txtNombreRuta.getText().trim();
            String tiempo = txtTiempoEstimado.getText().trim();
            double distancia = Double.parseDouble(txtDistancia.getText().trim());

            boolean ok = controladorRuta.actualizarRuta(idRuta, distancia, nombre, tiempo);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Ruta actualizada correctamente.");
                cargarRutasEnTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar ruta.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID o distancia inválidos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarRuta() {
        if (txtIdRuta.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona una ruta de la tabla para eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int idRuta = Integer.parseInt(txtIdRuta.getText().trim());

        int resp = JOptionPane.showConfirmDialog(this,
                "¿Seguro que deseas eliminar la ruta ID " + idRuta + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (resp == JOptionPane.YES_OPTION) {
            boolean ok = controladorRuta.eliminarRuta(idRuta);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Ruta eliminada correctamente.");
                cargarRutasEnTabla();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar ruta (puede estar relacionada a buses).",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}