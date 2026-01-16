package vista;

import controlador.ControladorConductor;
import modelo.Conductor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class ConductorWindow extends JFrame {

    private ControladorConductor controlador;

    private JTextField txtCedula, txtNombres, txtApellidos, txtTelefono;
    private JComboBox<String> cbLicencia;  // ✅ CAMBIADO: Ahora es ComboBox
    private DefaultTableModel modeloTabla;
    private JTable tabla;

    public ConductorWindow() {
        controlador = new ControladorConductor();
        initComponents();
        cargarConductores();
    }

    // ---------------- BOTONES COLOR BONITOS ----------------
    class ColorButton extends JButton {

        private Color bg;
        private Color hover;
        private boolean isHover;

        public ColorButton(String text, Color bg, Color hover) {
            super(text);
            this.bg = bg;
            this.hover = hover;
            this.isHover = false;

            setForeground(Color.WHITE);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            try {
                setFont(new Font("Segoe UI Emoji", Font.BOLD, 14));
            } catch (Exception e) {
                setFont(new Font("Segoe UI", Font.BOLD, 14));
            }

            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    isHover = true;
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    isHover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(isHover ? hover : bg);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 18, 18));

            super.paintComponent(g);
            g2.dispose();
        }
    }

    // ------------------ INICIO UI ------------------
    private void initComponents() {
        setTitle("Gestión de Conductores");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // ---------------- HEADER CON DEGRADADO (SIN BOTÓN CERRAR) ----------------
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(
                        0, 0, new Color(16, 185, 129),
                        getWidth(), 0, new Color(5, 150, 105)
                ));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(0, 110));
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titulo = new JLabel("👨‍✈️ Gestión de Conductores");
        try {
            titulo.setFont(new Font("Segoe UI Emoji", Font.BOLD, 28));
        } catch (Exception e) {
            titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        }
        titulo.setForeground(Color.WHITE);

        header.add(titulo, BorderLayout.WEST);
        // ⚠️ NO SE AGREGA BOTÓN CERRAR

        // ---------------- FORMULARIO ----------------
        JPanel form = new JPanel(new GridLayout(3, 4, 10, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Datos del Conductor"));

        Font f = new Font("Segoe UI", Font.PLAIN, 15);

        JLabel lblCedula = new JLabel("Cédula:");
        JLabel lblNombres = new JLabel("Nombres:");
        JLabel lblApellidos = new JLabel("Apellidos:");
        JLabel lblTelefono = new JLabel("Teléfono:");
        JLabel lblLicencia = new JLabel("Licencia:");

        lblCedula.setFont(f);
        lblNombres.setFont(f);
        lblApellidos.setFont(f);
        lblTelefono.setFont(f);
        lblLicencia.setFont(f);

        txtCedula = new JTextField();
        txtNombres = new JTextField();
        txtApellidos = new JTextField();
        txtTelefono = new JTextField();
        
        // ✅ COMBOBOX PARA LICENCIA
        cbLicencia = new JComboBox<>(new String[]{
            "C",
            "D"
        });
        cbLicencia.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        form.add(lblCedula);
        form.add(txtCedula);
        form.add(lblNombres);
        form.add(txtNombres);
        form.add(lblApellidos);
        form.add(txtApellidos);
        form.add(lblTelefono);
        form.add(txtTelefono);
        form.add(lblLicencia);
        form.add(cbLicencia);  // ✅ CAMBIADO: ComboBox en lugar de TextField

        // ---------------- TABLA ----------------
        String[] columnas = {"Cédula", "Nombres", "Apellidos", "Teléfono", "Licencia"};

        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        tabla.setRowHeight(28);

        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabla.getTableHeader().setBackground(Color.WHITE);
        tabla.getTableHeader().setForeground(Color.BLACK);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) cargarFormulario();
        });

        JScrollPane scroll = new JScrollPane(tabla);

        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBackground(new Color(245, 245, 245));
        centro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centro.add(form, BorderLayout.NORTH);
        centro.add(scroll, BorderLayout.CENTER);

        // ---------------- BOTONES ----------------
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        botones.setBackground(Color.WHITE);

        ColorButton btnNuevo = new ColorButton("🧹 Nuevo", new Color(107, 114, 128), new Color(156, 163, 175));
        ColorButton btnGuardar = new ColorButton("💾 Guardar", new Color(34, 197, 94), new Color(22, 163, 74));
        ColorButton btnActualizar = new ColorButton("✏️ Actualizar", new Color(59, 130, 246), new Color(37, 99, 235));
        ColorButton btnEliminar = new ColorButton("🗑️ Eliminar", new Color(239, 68, 68), new Color(220, 38, 38));
        ColorButton btnBuscar = new ColorButton("🔍 Buscar", new Color(234, 179, 8), new Color(202, 138, 4));

        btnNuevo.addActionListener(e -> limpiar());
        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());

        botones.add(btnNuevo);
        botones.add(btnGuardar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnBuscar);

        // -------- ARMAR VENTANA --------
        add(header, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
    }

    // ---------------- CRUD ----------------

    private void cargarConductores() {
        modeloTabla.setRowCount(0);
        List<Conductor> lista = controlador.listarConductores();

        for (Conductor c : lista) {
            modeloTabla.addRow(new Object[]{
                    c.getCedula(),
                    c.getNombres(),
                    c.getApellidos(),
                    c.getTelefono(),
                    c.getLicencia()
            });
        }
    }

    private void limpiar() {
        txtCedula.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        cbLicencia.setSelectedIndex(0);  // ✅ CAMBIADO: Reiniciar ComboBox
        tabla.clearSelection();
    }

    private void cargarFormulario() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            txtCedula.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNombres.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtApellidos.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtTelefono.setText(modeloTabla.getValueAt(fila, 3).toString());
            
            // ✅ CAMBIADO: Seleccionar el tipo de licencia en el ComboBox
            String licenciaTabla = modeloTabla.getValueAt(fila, 4).toString();
            cbLicencia.setSelectedItem(licenciaTabla);
        }
    }

    private void guardar() {
        String c = txtCedula.getText();
        String n = txtNombres.getText();
        String a = txtApellidos.getText();
        String t = txtTelefono.getText();
        String l = cbLicencia.getSelectedItem().toString();  // ✅ CAMBIADO: Obtener del ComboBox

        if (c.isEmpty() || n.isEmpty() || a.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete los campos obligatorios.");
            return;
        }

        if (controlador.registrarConductor(c, n, a, t, l)) {
            JOptionPane.showMessageDialog(this, "Conductor registrado.");
            cargarConductores();
            limpiar();
        }
    }

    private void actualizar() {
        String c = txtCedula.getText();
        String n = txtNombres.getText();
        String a = txtApellidos.getText();
        String t = txtTelefono.getText();
        String l = cbLicencia.getSelectedItem().toString();  // ✅ CAMBIADO: Obtener del ComboBox

        if (c.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la cédula a actualizar.");
            return;
        }

        if (controlador.actualizarConductor(c, n, a, t, l)) {
            JOptionPane.showMessageDialog(this, "Conductor actualizado.");
            cargarConductores();
        }
    }

    private void eliminar() {
        String c = txtCedula.getText();

        if (c.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la cédula a eliminar.");
            return;
        }

        int conf = JOptionPane.showConfirmDialog(this,
                "¿Eliminar conductor " + c + "?", "Confirmar", JOptionPane.YES_NO_OPTION);

        if (conf == JOptionPane.YES_OPTION) {
            if (controlador.eliminarConductor(c)) {
                JOptionPane.showMessageDialog(this, "Conductor eliminado.");
                cargarConductores();
                limpiar();
            }
        }
    }

    private void buscar() {
        String c = txtCedula.getText();

        if (c.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la cédula a buscar.");
            return;
        }

        Conductor con = controlador.buscarConductor(c);
        if (con != null) {
            txtNombres.setText(con.getNombres());
            txtApellidos.setText(con.getApellidos());
            txtTelefono.setText(con.getTelefono());
            cbLicencia.setSelectedItem(con.getLicencia());  // ✅ CAMBIADO: Seleccionar en ComboBox
        } else {
            JOptionPane.showMessageDialog(this, "No encontrado.");
        }
    }
}